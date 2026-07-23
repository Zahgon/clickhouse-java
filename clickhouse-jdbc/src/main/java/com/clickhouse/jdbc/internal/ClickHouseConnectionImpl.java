package com.clickhouse.jdbc.internal;

import java.io.Serializable;
import java.net.URI;
import java.sql.ClientInfoStatus;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.NClob;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLClientInfoException;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.Savepoint;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import java.util.TimeZone;
import java.util.Map.Entry;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import com.clickhouse.client.ClickHouseClient;
import com.clickhouse.client.ClickHouseClientBuilder;
import com.clickhouse.client.ClickHouseConfig;
import com.clickhouse.client.ClickHouseException;
import com.clickhouse.client.ClickHouseNode;
import com.clickhouse.client.ClickHouseNodeSelector;
import com.clickhouse.client.ClickHouseNodes;
import com.clickhouse.client.ClickHouseParameterizedQuery;
import com.clickhouse.client.ClickHouseRequest;
import com.clickhouse.client.ClickHouseResponse;
import com.clickhouse.client.ClickHouseTransaction;
import com.clickhouse.client.ClickHouseRequest.Mutation;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.client.http.config.ClickHouseHttpOption;
import com.clickhouse.config.ClickHouseDefaultOption;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.config.ClickHouseRenameMethod;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.data.ClickHouseValues;
import com.clickhouse.data.ClickHouseVersion;
import com.clickhouse.jdbc.*;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;
import com.clickhouse.jdbc.internal.ClickHouseJdbcUrlParser.ConnectionInfo;
import com.clickhouse.jdbc.parser.ClickHouseSqlParser;
import com.clickhouse.jdbc.parser.ClickHouseSqlStatement;
import com.clickhouse.jdbc.parser.ParseHandler;
import com.clickhouse.jdbc.parser.StatementType;

@Deprecated
public class ClickHouseConnectionImpl extends JdbcWrapper implements ClickHouseConnection {

    private static final Logger log = LoggerFactory.getLogger(ClickHouseConnectionImpl.class);

    static final String SETTING_READONLY = "readonly";

    static final String SETTING_MAX_INSERT_BLOCK = "max_insert_block_size";

    static final String SETTING_LW_DELETE = "allow_experimental_lightweight_delete";

    static final ClickHouseDefaultOption CUSTOM_CONFIG = new ClickHouseDefaultOption("custom_jdbc_config", "custom_jdbc_config");

    private static final String SQL_GET_SERVER_INFO = "select currentUser() user, timezone() timezone, version() version, " + getSetting(SETTING_READONLY, ClickHouseDataType.UInt8) + ", " + getSetting(ClickHouseTransaction.SETTING_THROW_ON_UNSUPPORTED_QUERY_INSIDE_TRANSACTION, ClickHouseDataType.Int8) + ", " + getSetting(ClickHouseTransaction.SETTING_WAIT_CHANGES_BECOME_VISIBLE_AFTER_COMMIT_MODE, ClickHouseDataType.String) + "," + getSetting(ClickHouseTransaction.SETTING_IMPLICIT_TRANSACTION, ClickHouseDataType.Int8) + ", " + getSetting(SETTING_MAX_INSERT_BLOCK, ClickHouseDataType.UInt64) + ", " + getSetting(SETTING_LW_DELETE, ClickHouseDataType.Int8) + ", " + getSetting((String) CUSTOM_CONFIG.getEffectiveDefaultValue(), ClickHouseDataType.String) + " FORMAT RowBinaryWithNamesAndTypes";

    private static String getSetting(String setting, ClickHouseDataType type) {
        return getSetting(setting, type, null);
    }

    private static String getSetting(String setting, ClickHouseDataType type, String defaultValue) {
        StringBuilder builder = new StringBuilder();
        if (type == ClickHouseDataType.String) {
            builder.append("(ifnull((select value from system.settings where name = '").append(setting).append("'), ");
        } else {
            builder.append("to").append(type.name()).append("(ifnull((select value from system.settings where name = '").append(setting).append("'), ");
        }
        if (ClickHouseChecker.isNullOrEmpty(defaultValue)) {
            builder.append(type.getMaxPrecision() > 0 ? (type.isSigned() ? "'-1'" : "'0'") : "''");
        } else {
            builder.append('\'').append(defaultValue).append('\'');
        }
        return builder.append(")) as ").append(setting).toString();
    }

    protected static ClickHouseRecord getServerInfo(ClickHouseNode node, ClickHouseRequest<?> request, boolean createDbIfNotExist) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final JdbcConfig jdbcConf;

    private final ClickHouseClient client;

    private final ClickHouseRequest<?> clientRequest;

    private boolean autoCommit;

    private boolean closed;

    private String database;

    private boolean readOnly;

    private int networkTimeout;

    private int rsHoldability;

    private int txIsolation;

    private final Optional<TimeZone> clientTimeZone;

    private final Calendar defaultCalendar;

    private final TimeZone jvmTimeZone;

    private final TimeZone serverTimeZone;

    private final ClickHouseVersion serverVersion;

    private final String user;

    private final int initialReadOnly;

    private final int initialNonTxQuerySupport;

    private final String initialTxCommitWaitMode;

    private final int initialImplicitTx;

    private final long initialMaxInsertBlockSize;

    // 0 - unsupported; 1 - experimental support; 2 - always support
    private final int initialDeleteSupport;

    private final Map<String, Class<?>> typeMap;

    private final AtomicReference<JdbcTransaction> txRef;

    protected JdbcTransaction createTransaction() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JdbcSavepoint createSavepoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureOpen() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureSupport(String feature, boolean silent) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureTransactionSupport() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<ClickHouseColumn> getTableColumns(String dbName, String tableName, String columns) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getDatabase() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // for testing purpose
    final JdbcTransaction getJdbcTrasaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseConnectionImpl(String url) throws SQLException {
        this(url, new Properties());
    }

    public ClickHouseConnectionImpl(String url, Properties properties) throws SQLException {
        this(ClickHouseJdbcUrlParser.parse(url, properties));
    }

    public ClickHouseConnectionImpl(ConnectionInfo connInfo) throws SQLException {
        Properties props = connInfo.getProperties();
        jvmTimeZone = TimeZone.getDefault();
        if (props.get("disable_frameworks_detection") == null || !props.get("disable_frameworks_detection").toString().equalsIgnoreCase("true")) {
            DriverV1.frameworksDetected = DriverV1.FrameworksDetection.getFrameworksDetected();
            if (DriverV1.frameworksDetected != null)
                props.setProperty(ClickHouseClientOption.PRODUCT_NAME.getKey(), props.getProperty(ClickHouseClientOption.PRODUCT_NAME.getKey()) + DriverV1.frameworksDetected);
        }
        ClickHouseClientBuilder clientBuilder = ClickHouseClient.builder().options(DriverV1.toClientOptions(props)).defaultCredentials(connInfo.getDefaultCredentials());
        ClickHouseNodes nodes = connInfo.getNodes();
        final ClickHouseNode node;
        final ClickHouseClient initialClient;
        final ClickHouseRequest<?> initialRequest;
        if (nodes.isSingleNode()) {
            try {
                node = nodes.apply(nodes.getNodeSelector());
            } catch (Exception e) {
                throw SqlExceptionUtils.clientError("Failed to get single-node", e);
            }
            initialClient = clientBuilder.nodeSelector(ClickHouseNodeSelector.of(node.getProtocol())).build();
            initialRequest = initialClient.read(node);
        } else {
            log.debug("Selecting node from: %s", nodes);
            // use dummy client
            initialClient = clientBuilder.build();
            initialRequest = initialClient.read(nodes);
            try {
                node = initialRequest.getServer();
            } catch (Exception e) {
                throw SqlExceptionUtils.clientError("No healthy node available", e);
            }
        }
        log.debug("Connecting to: %s", node);
        ClickHouseConfig config = initialRequest.getConfig();
        String currentUser = null;
        TimeZone timeZone = null;
        ClickHouseVersion version = null;
        ClickHouseRecord r = null;
        if (config.hasServerInfo()) {
            // when both serverTimeZone and serverVersion are configured
            timeZone = config.getServerTimeZone();
            version = config.getServerVersion();
            if (connInfo.getJdbcConfig().isCreateDbIfNotExist()) {
                r = getServerInfo(node, initialRequest, true);
            }
        } else {
            r = getServerInfo(node, initialRequest, connInfo.getJdbcConfig().isCreateDbIfNotExist());
            currentUser = r.getValue(0).asString();
            String tz = r.getValue(1).asString();
            String ver = r.getValue(2).asString();
            version = ClickHouseVersion.of(ver);
            // https://github.com/ClickHouse/ClickHouse/commit/486d63864bcc6e15695cd3e9f9a3f83a84ec4009
            if (version.check("(,20.7)")) {
                throw SqlExceptionUtils.unsupportedError("We apologize, but this driver only works with ClickHouse servers 20.7 and above. " + "Please consider to upgrade your server to a more recent version.");
            }
            if (ClickHouseChecker.isNullOrBlank(tz)) {
                tz = "UTC";
            }
            // tsTimeZone.hasSameRules(ClickHouseValues.UTC_TIMEZONE)
            timeZone = "UTC".equals(tz) ? ClickHouseValues.UTC_TIMEZONE : TimeZone.getTimeZone(tz);
            // update request and corresponding config
            initialRequest.option(ClickHouseClientOption.SERVER_TIME_ZONE, tz).option(ClickHouseClientOption.SERVER_VERSION, ver);
        }
        final boolean useLightWeightDelete = version.check("[23.3,)");
        if (r != null) {
            initialReadOnly = r.getValue(3).asInteger();
            initialNonTxQuerySupport = r.getValue(4).asInteger();
            initialTxCommitWaitMode = r.getValue(5).asString().toLowerCase(Locale.ROOT);
            initialImplicitTx = r.getValue(6).asInteger();
            initialMaxInsertBlockSize = r.getValue(7).asLong();
            initialDeleteSupport = useLightWeightDelete ? 2 : r.getValue(8).asInteger();
            String customConf = ClickHouseUtils.unescape(r.getValue(9).asString());
            if (ClickHouseChecker.isNullOrBlank(customConf)) {
                jdbcConf = connInfo.getJdbcConfig();
                client = initialClient;
                clientRequest = initialRequest;
            } else {
                initialClient.close();
                Properties newProps = ClickHouseJdbcUrlParser.newProperties();
                Map<String, String> options = ClickHouseUtils.extractParameters(customConf, null);
                boolean resetAll = Boolean.parseBoolean(options.get("*"));
                if (resetAll) {
                    clientBuilder.clearOptions();
                } else {
                    newProps.putAll(connInfo.getJdbcConfig().getProperties());
                    newProps.putAll(props);
                }
                newProps.putAll(options);
                jdbcConf = new JdbcConfig(newProps);
                Map<ClickHouseOption, Serializable> clientOpts = ClickHouseConfig.toClientOptions(newProps);
                clientBuilder.options(clientOpts);
                client = clientBuilder.build();
                clientRequest = client.read(node);
                if (resetAll && !initialRequest.getSettings().isEmpty()) {
                    clientRequest.clearSettings();
                }
                clientRequest.option(ClickHouseClientOption.SERVER_TIME_ZONE, timeZone.getID()).option(ClickHouseClientOption.SERVER_VERSION, version.toString());
                // two issues:
                // 1) inefficient but definitely better than re-creating nodes in a cluster
                // 2) client.read(node) won't work - you have to use clientRequest.copy()
                for (Entry<ClickHouseOption, Serializable> o : clientOpts.entrySet()) {
                    clientRequest.option(o.getKey(), o.getValue());
                }
                if (resetAll) {
                    clientRequest.freezeOptions().freezeSettings();
                }
                config = clientRequest.getConfig();
            }
        } else {
            jdbcConf = connInfo.getJdbcConfig();
            initialReadOnly = initialRequest.getSetting(SETTING_READONLY, 0);
            initialNonTxQuerySupport = initialRequest.getSetting(ClickHouseTransaction.SETTING_THROW_ON_UNSUPPORTED_QUERY_INSIDE_TRANSACTION, 1);
            initialTxCommitWaitMode = initialRequest.getSetting(ClickHouseTransaction.SETTING_WAIT_CHANGES_BECOME_VISIBLE_AFTER_COMMIT_MODE, "wait_unknown");
            initialImplicitTx = initialRequest.getSetting(ClickHouseTransaction.SETTING_IMPLICIT_TRANSACTION, 0);
            initialMaxInsertBlockSize = initialRequest.getSetting(SETTING_MAX_INSERT_BLOCK, 0L);
            initialDeleteSupport = initialRequest.getSetting(SETTING_LW_DELETE, useLightWeightDelete ? 2 : 0);
            client = initialClient;
            clientRequest = initialRequest;
        }
        this.autoCommit = !jdbcConf.isJdbcCompliant() || jdbcConf.isAutoCommit();
        this.closed = false;
        this.database = config.getDatabase();
        this.clientRequest.use(this.database);
        this.readOnly = clientRequest.getSetting(SETTING_READONLY, initialReadOnly) != 0;
        this.networkTimeout = 0;
        this.rsHoldability = ResultSet.HOLD_CURSORS_OVER_COMMIT;
        if (isTransactionSupported()) {
            this.txIsolation = Connection.TRANSACTION_REPEATABLE_READ;
            if (jdbcConf.isJdbcCompliant() && !this.readOnly) {
                if (!this.clientRequest.hasSetting(ClickHouseTransaction.SETTING_THROW_ON_UNSUPPORTED_QUERY_INSIDE_TRANSACTION)) {
                    this.clientRequest.set(ClickHouseTransaction.SETTING_THROW_ON_UNSUPPORTED_QUERY_INSIDE_TRANSACTION, 0);
                }
                // .set(ClickHouseTransaction.SETTING_WAIT_CHANGES_BECOME_VISIBLE_AFTER_COMMIT_MODE,
                // "wait_unknown");
            }
        } else {
            this.txIsolation = jdbcConf.isJdbcCompliant() ? Connection.TRANSACTION_READ_COMMITTED : Connection.TRANSACTION_NONE;
        }
        this.user = currentUser != null ? currentUser : node.getCredentials(config).getUserName();
        this.serverTimeZone = timeZone;
        if (config.isUseServerTimeZone()) {
            clientTimeZone = Optional.empty();
            // with respect of default locale
            defaultCalendar = new GregorianCalendar();
        } else {
            clientTimeZone = Optional.of(config.getUseTimeZone());
            defaultCalendar = new GregorianCalendar(clientTimeZone.get());
        }
        this.serverVersion = version;
        this.typeMap = new HashMap<>(jdbcConf.getTypeMap());
        this.txRef = new AtomicReference<>(this.autoCommit ? null : createTransaction());
    }

    @Override
    public String nativeSQL(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAutoCommit(boolean autoCommit) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getAutoCommit() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void begin() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void commit() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void rollback() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isClosed() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DatabaseMetaData getMetaData() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setReadOnly(boolean readOnly) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReadOnly() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCatalog(String catalog) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCatalog() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTransactionIsolation(int level) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getTransactionIsolation() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SQLWarning getWarnings() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clearWarnings() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Class<?>> getTypeMap() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTypeMap(Map<String, Class<?>> map) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setHoldability(int holdability) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getHoldability() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Savepoint setSavepoint() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Savepoint setSavepoint(String name) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void rollback(Savepoint savepoint) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void releaseSavepoint(Savepoint savepoint) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseStatement createStatement(int resultSetType, int resultSetConcurrency, int resultSetHoldability) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PreparedStatement prepareStatement(String sql, int resultSetType, int resultSetConcurrency, int resultSetHoldability) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NClob createNClob() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isValid(int timeout) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setClientInfo(String name, String value) throws SQLClientInfoException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setClientInfo(Properties properties) throws SQLClientInfoException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getClientInfo(String name) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Properties getClientInfo() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSchema(String schema) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSchema() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void abort(Executor executor) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNetworkTimeout(Executor executor, int milliseconds) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNetworkTimeout() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseConfig getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean allowCustomSetting() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCurrentDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCurrentDatabase(String db, boolean check) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCurrentUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Calendar getDefaultCalendar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TimeZone> getEffectiveTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TimeZone getJvmTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TimeZone getServerTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseVersion getServerVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseTransaction getTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URI getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JdbcConfig getJdbcConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getMaxInsertBlockSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTransactionSupported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isImplicitTransactionSupported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String newQueryId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseSqlStatement[] parse(String sql, ClickHouseConfig config, Map<String, Serializable> settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isWrapperFor(Class<?> iface) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T unwrap(Class<T> iface) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
