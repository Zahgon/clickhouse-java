package com.clickhouse.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import com.clickhouse.client.ClickHouseRequest.Mutation;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.client.config.ClickHouseDefaults;
import com.clickhouse.config.ClickHouseBufferingMode;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseCompression;
import com.clickhouse.data.ClickHouseDataConfig;
import com.clickhouse.data.ClickHouseDataStreamFactory;
import com.clickhouse.data.ClickHouseFile;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHousePassThruStream;
import com.clickhouse.data.ClickHousePipedOutputStream;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;
import com.clickhouse.data.ClickHouseWriter;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;

/**
 * A unified interface defines Java client for ClickHouse. A client can only
 * connect to one {@link ClickHouseNode} at a time. When switching from one node
 * to another, connection made to previous node will be closed automatically
 * before new connection being established.
 *
 * <p>
 * To decouple from concrete implementation tied to specific protocol, it is
 * recommended to use {@link #builder()} for instantiation. In order to register
 * a new type of client, please add
 * {@code META-INF/services/com.clickhouse.client.ClickHouseClient} into your
 * artifact, so that {@code java.util.SerivceLoader} can discover the
 * implementation properly in runtime.
 */
@Deprecated
public interface ClickHouseClient extends AutoCloseable {

    Logger LOG = LoggerFactory.getLogger(ClickHouseClient.class);

    static ClickHouseClientBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ExecutorService getExecutorService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseOutputStream getRequestOutputStream(ClickHouseConfig config, OutputStream output, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseOutputStream getAsyncRequestOutputStream(ClickHouseConfig config, OutputStream output, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseInputStream getResponseInputStream(ClickHouseConfig config, InputStream input, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("squid:S2095")
    static ClickHouseInputStream getAsyncResponseInputStream(ClickHouseConfig config, InputStream input, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> T run(Callable<T> task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void run(Runnable task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> CompletableFuture<T> submit(Callable<T> task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<Void> submit(Runnable task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<ClickHouseResponseSummary> dump(ClickHouseNode server, String tableOrQuery, ClickHousePassThruStream stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<ClickHouseResponseSummary> dump(ClickHouseNode server, String tableOrQuery, String file, ClickHouseCompression compression, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<ClickHouseResponseSummary> dump(ClickHouseNode server, String tableOrQuery, OutputStream output, ClickHouseCompression compression, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<ClickHouseResponseSummary> load(ClickHouseNode server, String table, ClickHousePassThruStream stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<ClickHouseResponseSummary> load(ClickHouseNode server, String table, ClickHouseWriter writer, ClickHouseCompression compression, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<ClickHouseResponseSummary> load(ClickHouseNode server, String table, String file, ClickHouseCompression compression, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<ClickHouseResponseSummary> load(ClickHouseNode server, String table, InputStream input, ClickHouseCompression compression, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseClient newInstance(ClickHouseProtocol... preferredProtocols) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseClient newInstance(ClickHouseCredentials defaultCredentials, ClickHouseProtocol... preferredProtocols) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<List<ClickHouseResponseSummary>> send(ClickHouseNode server, String sql, String... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<ClickHouseResponseSummary> send(ClickHouseNode server, String sql, Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<List<ClickHouseResponseSummary>> send(ClickHouseNode server, String sql, List<ClickHouseColumn> columns, Object[]... params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<List<ClickHouseResponseSummary>> send(ClickHouseNode server, String sql, ClickHouseValue[] templates, Object[]... params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CompletableFuture<List<ClickHouseResponseSummary>> send(ClickHouseNode server, String sql, String[][] params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean accept(ClickHouseProtocol protocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseRequest<?> read(String endpoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseRequest<?> read(ClickHouseNodes nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseRequest<?> read(ClickHouseNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseRequest<?> read(Function<ClickHouseNodeSelector, ClickHouseNode> nodeFunc, Map<ClickHouseOption, Serializable> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Mutation write(ClickHouseNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an immutable copy of the request if it's not sealed, and sends it to
     * a node hold by the request(e.g. {@link ClickHouseNode} returned from
     * {@code request.getServer()}). Connection will be made for the first-time
     * invocation, and then it will be reused in subsequential calls to the extract
     * same {@link ClickHouseNode} until {@link #close()} is invoked.
     *
     * @param request request object which will be sealed(immutable copy) upon
     *                execution, meaning you're free to make any change to this
     *                object(e.g. prepare for next call using different SQL
     *                statement) without impacting the execution
     * @return non-null future object to get result
     * @throws CompletionException when error occurred during execution
     */
    CompletableFuture<ClickHouseResponse> execute(ClickHouseRequest<?> request);

    default ClickHouseResponse executeAndWait(ClickHouseRequest<?> request) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the immutable configuration associated with this client. In most cases
     * it's the exact same one passed to {@link #init(ClickHouseConfig)} method for
     * initialization.
     *
     * @return non-null configuration associated with this client
     */
    ClickHouseConfig getConfig();

    default Class<? extends ClickHouseOption> getOptionClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void init(ClickHouseConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean ping(ClickHouseNode server, int timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void close();
}
