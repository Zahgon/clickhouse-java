package com.clickhouse.client;

import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.data.value.UnsignedLong;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;

/**
 * This class represents a transaction in ClickHouse. Besides transaction ID
 * {@code Tuple(snapshotVersion UInt64, localTxCounter UInt64, hostId UUID)}, it
 * also contains session ID and references to the connected server and client
 * for issuing queries.
 */
@Deprecated
public final class ClickHouseTransaction implements Serializable {

    /**
     * This class encapsulates transaction ID, which is defined as
     * {@code Tuple(snapshotVersion UInt64, localTxCounter UInt64, hostId UUID)}.
     */
    public static class XID implements Serializable {

        private static final long serialVersionUID = 4907177669971332404L;

        public static final XID EMPTY = new XID(0L, 0L, new UUID(0L, 0L).toString());

        public static XID of(List<?> list) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private final long snapshotVersion;

        private final long localTxCounter;

        private final String hostId;

        protected XID(long snapshotVersion, long localTxCounter, String hostId) {
            this.snapshotVersion = snapshotVersion;
            this.localTxCounter = localTxCounter;
            this.hostId = hostId;
        }

        public long getSnapshotVersion() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getLocalTransactionCounter() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getHostId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String asTupleString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final Logger log = LoggerFactory.getLogger(ClickHouseTransaction.class);

    private static final long serialVersionUID = -4618710299106666829L;

    private static final String[] NAMES = new String[] { "New", "Active", "Failed", "Commited", "RolledBack" };

    static final String QUERY_SELECT_TX_ID = "SELECT transactionID()";

    public static final String COMMAND_BEGIN = "BEGIN";

    public static final String COMMAND_COMMIT = "COMMIT";

    public static final String COMMAND_ROLLBACK = "ROLLBACK";

    // transaction state
    public static final int NEW = 0;

    public static final int ACTIVE = 1;

    public static final int FAILED = 2;

    public static final int COMMITTED = 3;

    public static final int ROLLED_BACK = 4;

    // reserved CSN - see
    // https://github.com/ClickHouse/ClickHouse/blob/master/src/Common/TransactionID.h
    // For transactions that are probably not committed (yet)
    public static final long CSN_UNKNOWN = 0L;

    // For changes were made without creating a transaction
    public static final long CSN_PREHISTORIC = 1L;

    // Special reserved values
    public static final long CSN_COMMITTING = 2L;

    public static final long CSN_EVERYTHING_VISIBLE = 3L;

    public static final long CSN_MAX_RESERVED = 32L;

    public static final String SETTING_IMPLICIT_TRANSACTION = "implicit_transaction";

    public static final String SETTING_THROW_ON_UNSUPPORTED_QUERY_INSIDE_TRANSACTION = "throw_on_unsupported_query_inside_transaction";

    public static final String SETTING_WAIT_CHANGES_BECOME_VISIBLE_AFTER_COMMIT_MODE = "wait_changes_become_visible_after_commit_mode";

    static void setImplicitTransaction(ClickHouseRequest<?> request, boolean enable) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final ClickHouseNode server;

    private final String sessionId;

    private final int timeout;

    private final boolean implicit;

    private final AtomicReference<XID> id;

    private final AtomicInteger state;

    /**
     * Constructs a unique transaction in {@link #ACTIVE} state.
     * {@link ClickHouseRequestManager#createSessionId()} will be used to ensure
     * uniquness of the transaction.
     *
     * @param server   non-null server of the transaction
     * @param timeout  transaction timeout
     * @param implicit whether it's an implicit transaction or not
     * @throws ClickHouseException when failed to start transaction
     */
    protected ClickHouseTransaction(ClickHouseNode server, int timeout, boolean implicit) throws ClickHouseException {
        this.server = server;
        this.sessionId = ClickHouseRequestManager.getInstance().createSessionId();
        this.timeout = timeout < 1 ? 0 : timeout;
        this.implicit = implicit;
        this.id = new AtomicReference<>(XID.EMPTY);
        this.state = new AtomicInteger(NEW);
        try {
            id.updateAndGet(x -> {
                boolean success = false;
                try {
                    issue("BEGIN TRANSACTION", false, Collections.emptyMap());
                    XID txId = XID.of(issue(QUERY_SELECT_TX_ID).getValue(0).asTuple());
                    if (XID.EMPTY.equals(txId)) {
                        throw new ClickHouseTransactionException(ClickHouseTransactionException.ERROR_UNKNOWN_STATUS_OF_TRANSACTION, ClickHouseUtils.format("Failed to start transaction(implicit=%s)", implicit), this);
                    }
                    success = state.compareAndSet(NEW, ACTIVE);
                    return txId;
                } catch (ClickHouseException e) {
                    throw new IllegalStateException(e);
                } finally {
                    if (!success) {
                        state.compareAndSet(NEW, FAILED);
                    }
                }
            });
            log.debug("Began transaction(implicit=%s): %s", this.implicit, this);
        } catch (IllegalStateException e) {
            if (e.getCause() instanceof ClickHouseException) {
                throw (ClickHouseException) e.getCause();
            } else {
                throw e;
            }
        }
    }

    /**
     * Constructs a transaction in {@link #NEW} state, hence {@link #begin()} or
     * {@link #begin(Map)} must be called before commit/rollback and
     * {@link #isImplicit()} is always {@code false}.
     *
     * @param server    non-null server of the transaction
     * @param sessionId non-empty session ID for the transaction
     * @param timeout   transaction timeout
     * @param id        optional transaction ID
     */
    protected ClickHouseTransaction(ClickHouseNode server, String sessionId, int timeout, XID id) {
        this.server = server;
        this.sessionId = sessionId;
        this.timeout = timeout < 1 ? 0 : timeout;
        this.implicit = false;
        if (id == null || XID.EMPTY.equals(id)) {
            this.id = new AtomicReference<>(XID.EMPTY);
            this.state = new AtomicInteger(NEW);
        } else {
            this.id = new AtomicReference<>(id);
            this.state = new AtomicInteger(ACTIVE);
        }
    }

    protected void ensureTransactionId() throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final ClickHouseRecord issue(String command) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseRecord issue(String command, boolean sessionCheck, Map<String, Serializable> settings) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XID getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseNode getServer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSessionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isImplicit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNew() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCommitted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRolledBack() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void abort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void begin() throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void begin(Map<String, Serializable> settings) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void commit() throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void commit(Map<String, Serializable> settings) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void rollback() throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void rollback(Map<String, Serializable> settings) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void snapshot(long snapshotVersion) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void snapshot(long snapshotVersion, Map<String, Serializable> settings) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
