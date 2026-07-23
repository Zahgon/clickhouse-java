package com.clickhouse.config;

import java.io.Serializable;

/**
 * Configuration change listener.
 */
@Deprecated
public interface ClickHouseConfigChangeListener<T> {

    default void optionChanged(T source, ClickHouseOption option, Serializable oldValue, Serializable newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void propertyChanged(T source, String property, Object oldValue, Object newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void settingChanged(T source, String setting, Serializable oldValue, Serializable newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
