package com.clickhouse.client;

import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.StandardSocketOptions;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.FileChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseDataStreamFactory;
import com.clickhouse.data.ClickHouseFile;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHousePassThruStream;
import com.clickhouse.data.ClickHousePipedOutputStream;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;

@Deprecated
public class AbstractSocketClient implements AutoCloseable {

    static class SocketRequest {

        final ClickHouseConfig config;

        final ClickHouseInputStream in;

        final ClickHouseOutputStream out;

        final AtomicReference<Throwable> error;

        SocketRequest(ClickHouseConfig config, ClickHouseInputStream in, ClickHouseOutputStream out) {
            this.config = config;
            this.in = in;
            this.out = out;
            this.error = new AtomicReference<>(null);
        }

        boolean hasError() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isDone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static final String ERROR_INVALID_INPUT_STREAM = "Non-null unclosed input stream is required";

    public static final String ERROR_INVALID_OUTPUT_STREAM = "Non-null unclosed out stream is required";

    public static final String ERROR_READ_TIMEOUT = "Read timed out after waiting for more than %d ms";

    public static final String ERROR_WRITE_TIMEOUT = "Write timed out after waiting for more than %d ms";

    private static final Logger log = LoggerFactory.getLogger(AbstractSocketClient.class);

    private static final Map<String, ClickHouseSocketFactory> cache = Collections.synchronizedMap(new WeakHashMap<>());

    public static final ClickHouseSocketFactory getCustomSocketFactory(String className, ClickHouseSocketFactory defaultFactory, Class<?> forClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final Socket setSocketOptions(ClickHouseConfig config, Socket socket) throws SocketException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final SocketChannel setSocketOptions(ClickHouseConfig config, SocketChannel socket) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads raw request from the input stream.
     */
    private final AtomicReference<SocketRequest> request;

    private final SelectionKey selectionKey;

    private final AtomicReference<CompletableFuture<Boolean>> completed;

    protected SocketChannel getSocketChannel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected CompletableFuture<Boolean> processRequest(ClickHouseConfig config, ClickHouseInputStream in, ClickHouseOutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void setInterestOp(int op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void removeInterestOp(int op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onConnect(ClickHouseConfig config, SocketChannel channel) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean onRead(ClickHouseConfig config, SocketChannel sc, ClickHouseOutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected long onWrite(ClickHouseConfig config, SocketChannel sc, ClickHouseInputStream in, long startPosition) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean start() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AbstractSocketClient() throws IOException {
        this(new ClickHouseConfig());
    }

    public AbstractSocketClient(ClickHouseNode server) throws IOException {
        this(server.config);
        connect(server);
    }

    public AbstractSocketClient(ClickHouseConfig config) throws IOException {
        if (config == null) {
            config = new ClickHouseConfig();
        }
        this.request = new AtomicReference<>(null);
        SocketChannel channel = setSocketOptions(config, SocketChannel.open());
        channel.configureBlocking(false);
        this.selectionKey = channel.register(Selector.open(), 0, config);
        this.completed = new AtomicReference<>(null);
    }

    public CompletableFuture<Boolean> connect(ClickHouseNode server) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Boolean> connect(InetSocketAddress address) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // public ClickHouseInputStream getInputStream() {
    // return resp.getInputStream();
    // }
    // public ClickHouseOutputStream getOutputStream() {
    // return req;
    // }
    public boolean isActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isShutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InetSocketAddress localAddress() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InetSocketAddress remoteAddress() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseInputStream send(ClickHouseConfig config, ClickHouseInputStream rawRequest) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void send(ClickHouseConfig config, ClickHouseInputStream rawRequest, ClickHouseOutputStream responseStream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
