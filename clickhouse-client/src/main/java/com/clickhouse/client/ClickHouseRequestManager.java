package com.clickhouse.client;

import java.util.UUID;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseUtils;

/**
 * Request manager is responsible for generating query and session ID, as well
 * as transaction creation. {@link java.util.ServiceLoader} will search and
 * instantiate customized request manager first, and then fall back to default
 * implementation if no luck.
 */
@Deprecated
public class ClickHouseRequestManager {

    /**
     * Inner class for static initialization.
     */
    static final class InstanceHolder {

        private static final ClickHouseRequestManager instance = ClickHouseUtils.getService(ClickHouseRequestManager.class, ClickHouseRequestManager::new);

        private InstanceHolder() {
        }
    }

    public static ClickHouseRequestManager getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String createQueryId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String createSessionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String createUniqueId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseTransaction createImplicitTransaction(ClickHouseRequest<?> request) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseTransaction createTransaction(ClickHouseRequest<?> request) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseTransaction createTransaction(ClickHouseRequest<?> request, int timeout) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseTransaction createTransaction(ClickHouseNode server, int timeout) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseTransaction getOrStartTransaction(ClickHouseRequest<?> request) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseTransaction getOrStartTransaction(ClickHouseRequest<?> request, int timeout) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
