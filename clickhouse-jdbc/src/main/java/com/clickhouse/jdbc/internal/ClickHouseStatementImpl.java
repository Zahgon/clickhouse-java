package com.clickhouse.jdbc.internal;

import com.clickhouse.client.ClickHouseClient;
import com.clickhouse.client.ClickHouseConfig;
import com.clickhouse.client.ClickHouseException;
import com.clickhouse.client.ClickHouseNode;
import com.clickhouse.client.ClickHouseRequest;
import com.clickhouse.client.ClickHouseRequest.Mutation;
import com.clickhouse.client.ClickHouseResponse;
import com.clickhouse.client.ClickHouseResponseSummary;
import com.clickhouse.client.ClickHouseSimpleResponse;
import com.clickhouse.client.ClickHouseTransaction;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.client.config.ClickHouseDefaults;
import com.clickhouse.config.ClickHouseConfigChangeListener;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseCompression;
import com.clickhouse.data.ClickHouseDataProcessor;
import com.clickhouse.data.ClickHouseDataStreamFactory;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.ClickHouseExternalTable;
import com.clickhouse.data.ClickHouseFile;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.data.ClickHouseValues;
import com.clickhouse.jdbc.ClickHouseConnection;
import com.clickhouse.jdbc.ClickHouseResultSet;
import com.clickhouse.jdbc.ClickHouseStatement;
import com.clickhouse.jdbc.JdbcTypeMapping;
import com.clickhouse.jdbc.JdbcWrapper;
import com.clickhouse.jdbc.SqlExceptionUtils;
import com.clickhouse.jdbc.parser.ClickHouseSqlStatement;
import com.clickhouse.jdbc.parser.StatementType;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.file.Path;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.sql.SQLWarning;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;

@Deprecated
public class ClickHouseStatementImpl extends JdbcWrapper implements ClickHouseConfigChangeListener<ClickHouseRequest<?>>, ClickHouseStatement {

    private static final Logger log = LoggerFactory.getLogger(ClickHouseStatementImpl.class);

    private final ClickHouseConnection connection;

    private final ClickHouseRequest<?> request;

    private final int resultSetType;

    private final int resultSetConcurrency;

    private final int resultSetHoldability;

    private final List<ClickHouseSqlStatement> batchStmts;

    private boolean closed;

    private boolean closeOnCompletion;

    private String cursorName;

    private boolean escapeScan;

    private int fetchSize;

    private int maxFieldSize;

    private long maxRows;

    private OutputStream mirroredOutput;

    private int nullAsDefault;

    private boolean poolable;

    private volatile String queryId;

    private int queryTimeout;

    private ClickHouseResultSet currentResult;

    private long currentUpdateCount;

    private ClickHouseDataProcessor processor;

    protected final JdbcTypeMapping mapper;

    protected ClickHouseSqlStatement[] parsedStmts;

    private HashSet<String> getRequestRoles(ClickHouseSqlStatement stmt) {
        HashSet<String> roles = new HashSet<>();
        Map<String, String> settings = stmt.getSettings();
        int i = 0;
        String role;
        while ((role = settings.get("_ROLE_" + i)) != null) {
            roles.add(role);
            i++;
        }
        return roles;
    }

    private ClickHouseResponse getLastResponse(Map<ClickHouseOption, Serializable> options, List<ClickHouseExternalTable> tables, Map<String, String> settings) throws SQLException {
        boolean autoTx = connection.getAutoCommit() && connection.isTransactionSupported();
        // disable extremes
        if (parsedStmts.length > 1 && !request.getSessionId().isPresent()) {
            request.session(request.getManager().createSessionId());
        }
        ClickHouseResponse response = null;
        for (int i = 0, len = parsedStmts.length; i < len; i++) {
            ClickHouseSqlStatement stmt = parsedStmts[i];
            response = processSqlStatement(stmt);
            if (response != null) {
                updateResult(stmt, response);
                continue;
            }
            if (stmt.hasFormat()) {
                request.format(ClickHouseFormat.valueOf(stmt.getFormat()));
            }
            final HashSet<String> requestRoles = getRequestRoles(stmt);
            if (!requestRoles.isEmpty()) {
                request.set("_set_roles_stmt", requestRoles);
            }
            // TODO skip useless queries to reduce network calls and server load
            try {
                response = sendRequest(stmt.getSQL(), r -> r);
            } catch (Exception e) {
                throw SqlExceptionUtils.handle(e);
            } finally {
                request.removeSetting("_set_roles_stmt");
                if (response == null) {
                    // something went wrong
                } else if (i + 1 < len) {
                    response.close();
                    response = null;
                } else {
                    updateResult(stmt, response);
                }
            }
        }
        return response;
    }

    protected void ensureOpen() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseFile getFile(ClickHouseFile f, ClickHouseSqlStatement stmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseResponse processSqlStatement(ClickHouseSqlStatement stmt) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseResponse executeStatement(String stmt, Map<ClickHouseOption, Serializable> options, List<ClickHouseExternalTable> tables, Map<String, String> settings) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseResponse executeStatement(ClickHouseSqlStatement stmt, Map<ClickHouseOption, Serializable> options, List<ClickHouseExternalTable> tables, Map<String, String> settings) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ClickHouseResponse sendRequest(String sql, Function<ClickHouseRequest<?>, ClickHouseRequest<?>> preSeal) throws SQLException {
        boolean autoTx = connection.getAutoCommit() && connection.isTransactionSupported();
        ClickHouseRequest<?> req;
        ClickHouseTransaction tx = null;
        synchronized (request) {
            try {
                if (autoTx) {
                    if (connection.isImplicitTransactionSupported()) {
                        request.set(ClickHouseTransaction.SETTING_IMPLICIT_TRANSACTION, 1).transaction(null);
                    } else {
                        tx = request.getManager().createImplicitTransaction(request);
                        request.transaction(connection.getTransaction());
                    }
                } else {
                    try {
                        request.transaction(connection.getTransaction());
                    } catch (ClickHouseException e) {
                        throw SqlExceptionUtils.handle(e);
                    }
                }
                req = preSeal.apply(request).query(sql, queryId = connection.newQueryId()).seal();
            } catch (Exception e) {
                throw SqlExceptionUtils.handle(e);
            }
        }
        try {
            return req.executeAndWait();
        } catch (Exception e) {
            if (tx != null) {
                try {
                    tx.rollback();
                } catch (Exception ex) {
                    log.warn("Failed to rollback transaction", ex);
                }
            }
            throw SqlExceptionUtils.handle(e);
        } finally {
            try {
                request.transaction(null);
            } catch (Exception e) {
                throw SqlExceptionUtils.handle(ClickHouseException.of(e, req.getServer()));
            }
        }
    }

    protected int executeInsert(String sql, InputStream input) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseDataProcessor getDataProcessor(ClickHouseInputStream input, Map<String, Serializable> settings, ClickHouseColumn[] columns) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseDataProcessor getDataProcessor(ClickHouseOutputStream output, Map<String, Serializable> settings, ClickHouseColumn[] columns) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void resetDataProcessor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseSqlStatement getLastStatement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setLastStatement(ClickHouseSqlStatement stmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseSqlStatement parseSqlStatements(String sql) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseResultSet newEmptyResultSet() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ResultSet updateResult(ClickHouseSqlStatement stmt, ClickHouseResponse response) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseStatementImpl(ClickHouseConnectionImpl connection, ClickHouseRequest<?> request, int resultSetType, int resultSetConcurrency, int resultSetHoldability) throws SQLException {
        if (connection == null || request == null) {
            throw SqlExceptionUtils.clientError("Non-null connection and request are required");
        }
        this.connection = connection;
        this.request = request.setChangeListener(this);
        // TODO validate resultSet attributes
        this.resultSetType = ResultSet.TYPE_FORWARD_ONLY;
        this.resultSetConcurrency = ResultSet.CONCUR_READ_ONLY;
        this.resultSetHoldability = ResultSet.CLOSE_CURSORS_AT_COMMIT;
        this.closed = false;
        this.closeOnCompletion = true;
        this.fetchSize = connection.getJdbcConfig().getFetchSize();
        this.maxFieldSize = 0;
        this.maxRows = 0L;
        this.nullAsDefault = connection.getJdbcConfig().getNullAsDefault();
        this.poolable = false;
        this.queryId = null;
        this.queryTimeout = 0;
        this.currentResult = null;
        this.currentUpdateCount = -1L;
        this.mapper = connection.getJdbcTypeMapping();
        this.batchStmts = new LinkedList<>();
        ClickHouseConfig c = request.getConfig();
        setLargeMaxRows(c.getMaxResultRows());
        setQueryTimeout(c.getMaxExecutionTime());
        optionChanged(this.request, ClickHouseClientOption.FORMAT, null, null);
    }

    @Override
    public void optionChanged(ClickHouseRequest<?> source, ClickHouseOption option, Serializable oldValue, Serializable newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void settingChanged(ClickHouseRequest<?> source, String setting, Serializable oldValue, Serializable newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean execute(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet executeQuery(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long executeLargeUpdate(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int executeUpdate(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxFieldSize() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setMaxFieldSize(int max) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLargeMaxRows() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxRows() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLargeMaxRows(long max) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setMaxRows(int max) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setEscapeProcessing(boolean enable) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getQueryTimeout() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setQueryTimeout(int seconds) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cancel() throws SQLException {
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
    public void setCursorName(String name) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getResultSet() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLargeUpdateCount() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getUpdateCount() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getMoreResults() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFetchDirection(int direction) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getFetchDirection() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFetchSize(int rows) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getFetchSize() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getResultSetConcurrency() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getResultSetType() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addBatch(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clearBatch() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int[] executeBatch() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long[] executeLargeBatch() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getMoreResults(int current) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getGeneratedKeys() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int executeUpdate(String sql, int autoGeneratedKeys) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int executeUpdate(String sql, int[] columnIndexes) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int executeUpdate(String sql, String[] columnNames) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean execute(String sql, int autoGeneratedKeys) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean execute(String sql, int[] columnIndexes) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean execute(String sql, String[] columnNames) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getResultSetHoldability() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isClosed() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setPoolable(boolean poolable) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isPoolable() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void closeOnCompletion() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCloseOnCompletion() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseConnection getConnection() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseConfig getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OutputStream getMirroredOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setMirroredOutput(OutputStream out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNullAsDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNullAsDefault(int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseRequest<?> getRequest() {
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
