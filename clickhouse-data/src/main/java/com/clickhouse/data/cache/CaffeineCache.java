package com.clickhouse.data.cache;

import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import com.clickhouse.data.ClickHouseCache;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

/**
 * Cache based on Caffeine implementation. Please be aware that it's not really
 * a LRU cache.
 */
@Deprecated
public class CaffeineCache<K, V> implements ClickHouseCache<K, V> {

    private final Cache<K, V> cache;

    private final Function<K, V> loadFunc;

    public static <K, V> ClickHouseCache<K, V> create(int capacity, long expireSeconds, Function<K, V> loadFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected CaffeineCache(int capacity, long expireSeconds, Function<K, V> loadFunc) {
        this.cache = Caffeine.newBuilder().maximumSize(capacity).expireAfterAccess(expireSeconds, TimeUnit.SECONDS).build();
        this.loadFunc = Objects.requireNonNull(loadFunc, "Non-null load function is required");
    }

    @Override
    public V get(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T unwrap(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
