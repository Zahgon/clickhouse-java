package com.clickhouse.data;

import java.util.Optional;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

/**
 * This class represents a deferred value. It holds a reference to a
 * {@link Supplier} or {@link Future} to retrieve value only when {@link #get()}
 * or {@link #getOptional()} was called.
 */
@Deprecated
public final class ClickHouseDeferredValue<T> implements Supplier<T> {

    public static <T> ClickHouseDeferredValue<T> of(CompletableFuture<T> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> ClickHouseDeferredValue<T> of(CompletableFuture<T> future, long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> ClickHouseDeferredValue<T> of(Supplier<T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> ClickHouseDeferredValue<T> of(T value, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Supplier<T> supplier;

    private final AtomicReference<Optional<T>> value;

    private ClickHouseDeferredValue(Supplier<T> supplier, Optional<T> value) {
        this.supplier = supplier;
        this.value = new AtomicReference<>(value);
    }

    @Override
    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<T> getOptional() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
