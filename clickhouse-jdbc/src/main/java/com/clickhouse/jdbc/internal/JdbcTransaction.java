package com.clickhouse.jdbc.internal;

import java.sql.SQLException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import com.clickhouse.client.ClickHouseException;
import com.clickhouse.client.ClickHouseRequestManager;
import com.clickhouse.client.ClickHouseTransaction;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.logging.Logger;
import com.clickhouse.jdbc.SqlExceptionUtils;

@Deprecated
public class JdbcTransaction {

    static final String ACTION_COMMITTED = "committed";

    static final String ACTION_ROLLBACK = "rolled back";

    static final String ERROR_TX_NOT_STARTED = "Transaction not started";

    static final String ERROR_TX_STARTED = "Transaction has been started";

    protected final ClickHouseTransaction tx;

    protected final String id;

    protected final List<String> queries;

    protected final List<JdbcSavepoint> savepoints;

    JdbcTransaction() {
        this(null);
    }

    public JdbcTransaction(ClickHouseTransaction tx) {
        this.tx = tx;
        this.id = tx != null ? tx.getId().asTupleString() : ClickHouseRequestManager.getInstance().createUniqueId();
        this.queries = new LinkedList<>();
        this.savepoints = new LinkedList<>();
    }

    public boolean isNew() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void commit(Logger log) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void rollback(Logger log) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized List<String> getQueries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized List<JdbcSavepoint> getSavepoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized void logSavepointDetails(Logger log, JdbcSavepoint s, String action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized void logTransactionDetails(Logger log, String action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized String newQuery(String queryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized JdbcSavepoint newSavepoint(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized void toSavepoint(JdbcSavepoint savepoint) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
