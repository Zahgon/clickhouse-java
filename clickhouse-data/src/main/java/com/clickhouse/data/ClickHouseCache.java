package com.clickhouse.data;

import java.util.function.Function;
import com.clickhouse.data.cache.CaffeineCache;
import com.clickhouse.data.cache.JdkLruCache;

/**
 * Wrapper interface depicts essential methods required by a client-side cache.
 */
@Deprecated
public interface ClickHouseCache<K, V> {

    /**
     * Default cache size.
     */
    static final int DEFAULT_CACHE_SIZE = 50;

    static <K, V> ClickHouseCache<K, V> create(int capacity, long expireSeconds, Function<K, V> loadFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets value from cache if it exists.
     *
     * @param key key, in genernal should NOT be null
     * @return non-null value in general
     */
    V get(K key);

    /**
     * Gets inner cache object to gain more access.
     *
     * @param <T>   type of the cache
     * @param clazz non-null class of the cache
     * @return inner cache object
     * @throws NullPointerException when {@code clazz} is null
     */
    <T> T unwrap(Class<T> clazz);
}
