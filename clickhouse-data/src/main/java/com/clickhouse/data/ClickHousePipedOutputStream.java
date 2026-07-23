package com.clickhouse.data;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * SPSC(Single-producer single-consumer) channel for streaming.
 */
@Deprecated
public abstract class ClickHousePipedOutputStream extends ClickHouseOutputStream {

    protected static void handleWriteResult(CompletableFuture<?> future, long timeout, Runnable postCloseAction) throws UncheckedIOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static CompletableFuture<Void> writeAsync(ClickHouseWriter writer, ClickHousePipedOutputStream output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHousePipedOutputStream(Runnable postCloseAction) {
        super(null, postCloseAction);
    }

    public final ClickHouseInputStream getInputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets input stream to reada data being written into the output stream.
     *
     * @param postCloseAction custom action will be performed right after closing
     *                        the input stream
     * @return non-null input stream
     */
    public abstract ClickHouseInputStream getInputStream(Runnable postCloseAction);
}
