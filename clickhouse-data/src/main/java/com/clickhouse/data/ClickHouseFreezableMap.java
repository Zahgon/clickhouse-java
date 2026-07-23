package com.clickhouse.data;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Freezable map. Once the map is freezed, all writes will be discarded without
 * any error.
 */
@Deprecated
public class ClickHouseFreezableMap<K, V> implements Map<K, V> {

    public static <K, V> ClickHouseFreezableMap<K, V> of(Map<K, V> map, K... whiteListedKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final AtomicBoolean freezed;

    private final Map<K, V> map;

    private final List<K> whitelist;

    protected ClickHouseFreezableMap(Map<K, V> map, K... keys) {
        this.freezed = new AtomicBoolean(false);
        this.map = map;
        if (keys == null || keys.length == 0) {
            this.whitelist = Collections.emptyList();
        } else {
            List<K> list = new ArrayList<>(keys.length);
            for (K k : keys) {
                if (k != null && !list.contains(k)) {
                    list.add(k);
                }
            }
            this.whitelist = Collections.unmodifiableList(list);
        }
    }

    protected boolean isMutable(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsKey(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Entry<K, V>> entrySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V get(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<K> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V put(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putAll(Map<? extends K, ? extends V> m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V remove(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<V> values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseFreezableMap<K, V> freeze() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseFreezableMap<K, V> unfreeze() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFreezed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWhiteListed(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
