package com.clickhouse.data;

import java.io.IOException;
import java.io.Serializable;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import com.clickhouse.config.ClickHouseBufferingMode;
import com.clickhouse.data.format.ClickHouseBinaryFormatProcessor;
import com.clickhouse.data.format.ClickHouseRowBinaryProcessor;
import com.clickhouse.data.format.ClickHouseTabSeparatedProcessor;
import com.clickhouse.data.stream.BlockingPipedOutputStream;
import com.clickhouse.data.stream.CapacityPolicy;
import com.clickhouse.data.stream.NonBlockingPipedOutputStream;

/**
 * Factory class for creating objects to handle data stream.
 */
@Deprecated
public class ClickHouseDataStreamFactory {

    protected static final class DefaultExecutors {

        protected static final ExecutorService executor;

        protected static final ScheduledExecutorService scheduler;

        static {
            int coreThreads = 2 * Runtime.getRuntime().availableProcessors() + 1;
            if (coreThreads < ClickHouseUtils.MIN_CORE_THREADS) {
                coreThreads = ClickHouseUtils.MIN_CORE_THREADS;
            }
            executor = ClickHouseUtils.newThreadPool("ClickHouseWorker-", coreThreads, coreThreads, 0, 0, false);
            scheduler = Executors.newSingleThreadScheduledExecutor(new ClickHouseThreadFactory("ClickHouseScheduler-"));
        }

        private DefaultExecutors() {
        }
    }

    private static final ClickHouseDataStreamFactory instance = ClickHouseUtils.getService(ClickHouseDataStreamFactory.class, new ClickHouseDataStreamFactory());

    protected static final String ERROR_NO_DESERIALIZER = "No deserializer available because format %s does not support input";

    protected static final String ERROR_NO_SERIALIZER = "No serializer available because format %s does not support output";

    protected static final String ERROR_UNSUPPORTED_FORMAT = "Unsupported format: ";

    public static void handleCustomAction(Runnable postCloseAction) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseDataStreamFactory getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutorService getExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScheduledExecutorService getScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> CompletableFuture<T> runBlockingTask(Supplier<T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScheduledFuture<?> scheduleTask(Runnable task, long delay, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseDataProcessor getProcessor(ClickHouseDataConfig config, ClickHouseInputStream input, ClickHouseOutputStream output, Map<String, Serializable> settings, List<ClickHouseColumn> columns) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ClickHousePipedOutputStream createPipedOutputStream(ClickHouseDataConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHousePipedOutputStream createPipedOutputStream(ClickHouseDataConfig config, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHousePipedOutputStream createPipedOutputStream(ClickHouseDataConfig config, ClickHouseWriter writer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ClickHousePipedOutputStream createPipedOutputStream(int bufferSize, int queueSize, int timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHousePipedOutputStream createPipedOutputStream(int bufferSize, int queueSize, int timeout, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHousePipedOutputStream createPipedOutputStream(int bufferSize, int queueSize, int timeout, ClickHouseWriter writer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
