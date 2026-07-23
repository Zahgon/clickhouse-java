package com.clickhouse.client;

import java.io.IOException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Function;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.client.config.ClickHouseHealthCheckMethod;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;

/**
 * Base class for implementing a thread-safe ClickHouse client. It uses
 * {@link ReadWriteLock} to manage access to underlying connection.
 */
@Deprecated
public abstract class AbstractClient<T> implements ClickHouseClient {

    private static final Logger log = LoggerFactory.getLogger(AbstractClient.class);

    private boolean initialized = false;

    private ExecutorService executor = null;

    private ClickHouseConfig config = null;

    private ClickHouseNode server = null;

    private T connection = null;

    protected final ReadWriteLock lock = new ReentrantReadWriteLock();

    private boolean measureRequestTime = false;

    private void ensureInitialized() {
        if (!initialized) {
            throw new IllegalStateException("Please initialize the client first");
        }
    }

    // just for testing purpose
    final boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract boolean checkHealth(ClickHouseNode server, int timeout);

    protected CompletableFuture<ClickHouseResponse> failedResponse(Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final ExecutorService getExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets list of supported protocols.
     *
     * @return non-null list of supported protocols
     */
    protected abstract Collection<ClickHouseProtocol> getSupportedProtocols();

    protected final ClickHouseNode getServer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean checkConnection(T connection, ClickHouseNode requestServer, ClickHouseNode currentServer, ClickHouseRequest<?> request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new connection and optionally close existing connection. This
     * method will be called from {@link #getConnection(ClickHouseRequest)} as
     * needed.
     *
     * @param connection existing connection which may or may not be null
     * @param server     non-null requested server, returned from previous call of
     *                   {@code request.getServer()}
     * @param request    non-null request
     * @return new connection
     * @throws CompletionException when error occured
     */
    protected abstract T newConnection(T connection, ClickHouseNode server, ClickHouseRequest<?> request);

    /**
     * Closes a connection. This method will be called from {@link #close()}.
     *
     * @param connection connection to close
     * @param force      whether force to close the connection or not
     */
    protected abstract void closeConnection(T connection, boolean force);

    protected Object[] getAsyncExecArguments(ClickHouseRequest<?> sealedRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseResponse sendAsync(ClickHouseRequest<?> sealedRequest, Object... args) throws ClickHouseException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sends the request to server in a current thread.
     *
     * @param sealedRequest non-null sealed request
     * @return non-null response
     * @throws ClickHouseException when error server failed to process the request
     * @throws IOException         when error occurred sending the request
     */
    protected abstract ClickHouseResponse send(ClickHouseRequest<?> sealedRequest) throws ClickHouseException, IOException;

    protected final T getConnection(ClickHouseRequest<?> request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean accept(ClickHouseProtocol protocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseRequest<?> read(Function<ClickHouseNodeSelector, ClickHouseNode> nodeFunc, Map<ClickHouseOption, Serializable> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final ClickHouseConfig getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void init(ClickHouseConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<ClickHouseResponse> execute(ClickHouseRequest<?> request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean ping(ClickHouseNode server, int timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
