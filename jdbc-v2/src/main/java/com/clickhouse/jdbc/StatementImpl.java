package com.clickhouse.jdbc;

import com.clickhouse.client.api.ClientConfigProperties;
import com.clickhouse.client.api.data_formats.ClickHouseBinaryFormatReader;
import com.clickhouse.client.api.internal.ServerSettings;
import com.clickhouse.client.api.query.QueryResponse;
import com.clickhouse.client.api.query.QuerySettings;
import com.clickhouse.client.api.sql.SQLUtils;
import com.clickhouse.jdbc.internal.ExceptionUtils;
import com.clickhouse.jdbc.internal.FeatureManager;
import com.clickhouse.jdbc.internal.ParsedStatement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.net.SocketTimeoutException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

public class StatementImpl implements Statement, JdbcV2Wrapper {

    private static final Logger LOG = LoggerFactory.getLogger(StatementImpl.class);

    // Attributes
    ConnectionImpl connection;

    protected int queryTimeout;

    // Statement is not poolable by default
    protected boolean isPoolable = false;

    private final FeatureManager featureManager;

    // State
    private volatile boolean closed;

    // all result sets linked to this statement
    private final ConcurrentLinkedQueue<ResultSetImpl> resultSets;

    protected ResultSetImpl currentResultSet;

    protected long currentUpdateCount = -1;

    protected List<String> batch;

    private String lastStatementSql;

    private ParsedStatement parsedStatement;

    protected volatile String lastQueryId;

    private long maxRows;

    private boolean closeOnCompletion;

    private final boolean resultSetAutoClose;

    private int maxFieldSize;

    private boolean escapeProcessingEnabled;

    private final Supplier<String> queryIdGenerator;

    private int fetchSize = 1;

    // settings local to a statement
    protected QuerySettings localSettings;

    public StatementImpl(ConnectionImpl connection) throws SQLException {
        this.connection = connection;
        this.queryTimeout = 0;
        this.closed = false;
        this.batch = new ArrayList<>();
        this.maxRows = 0;
        this.localSettings = QuerySettings.merge(connection.getDefaultQuerySettings(), new QuerySettings());
        this.resultSets = new ConcurrentLinkedQueue<>();
        this.resultSetAutoClose = connection.getJdbcConfig().isSet(DriverProperties.RESULTSET_AUTO_CLOSE);
        this.escapeProcessingEnabled = true;
        this.featureManager = new FeatureManager(connection.getJdbcConfig());
        this.queryIdGenerator = connection.getJdbcConfig().getQueryIdGenerator();
    }

    protected void ensureOpen() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String parseJdbcEscapeSyntax(String sql) {
        LOG.trace("Original SQL: {}", sql);
        if (escapeProcessingEnabled) {
            sql = escapedSQLToNative(sql);
        }
        LOG.trace("Escaped SQL: {}", sql);
        return sql;
    }

    public static String escapedSQLToNative(String sql) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getLastStatementSql() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet executeQuery(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void closeCurrentResultSet() {
        if (currentResultSet != null) {
            LOG.debug("Previous result set is open [resultSet = " + currentResultSet + "]");
            // Closing request blindly assuming that user do not care about it anymore (DDL request for example)
            try {
                currentResultSet.close();
            } catch (Exception e) {
                LOG.error("Failed to close previous result set", e);
            } finally {
                // no need to remember we have closed it already
                currentResultSet = null;
            }
        }
    }

    protected String setLastQueryID(String queryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ResultSetImpl executeQueryImpl(String sql, QuerySettings settings) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void handleSocketTimeoutException(Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int executeUpdate(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected long executeUpdateImpl(String sql, QuerySettings settings) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void postUpdateActions() throws SQLException {
        if (parsedStatement.getUseDatabase() != null) {
            this.localSettings.setDatabase(parsedStatement.getUseDatabase());
        }
        if (parsedStatement.getRoles() != null) {
            this.connection.getClient().setDBRoles(parsedStatement.getRoles());
            this.localSettings.setDBRoles(parsedStatement.getRoles());
        }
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
    public int getMaxRows() throws SQLException {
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
    public boolean execute(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getResultSet() throws SQLException {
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

    private List<Integer> executeBatchImpl() throws SQLException {
        ensureOpen();
        List<Integer> results = new ArrayList<>();
        for (String sql : batch) {
            results.add(executeUpdate(sql));
        }
        clearBatch();
        return results;
    }

    @Override
    public ConnectionImpl getConnection() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings getLocalSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getMoreResults(int current) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Override -- because doesn't exist in Java 8
    public String enquoteLiteral(String val) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Override -- because doesn't exist in Java 8
    public String enquoteIdentifier(String identifier, boolean alwaysQuote) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Override -- because doesn't exist in Java 8
    public boolean isSimpleIdentifier(String identifier) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Override -- because doesn't exist in Java 8
    public String enquoteNCharLiteral(String val) throws SQLException {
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

    // called each time query is complete or result set is closed
    public void onResultSetClosed(ResultSetImpl resultSet) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCloseOnCompletion() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLargeUpdateCount() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLargeMaxRows(long max) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLargeMaxRows() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long[] executeLargeBatch() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long executeLargeUpdate(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long executeLargeUpdate(String sql, int autoGeneratedKeys) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long executeLargeUpdate(String sql, int[] columnIndexes) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long executeLargeUpdate(String sql, String[] columnNames) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLastQueryId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
