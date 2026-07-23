package com.clickhouse.config;

import java.io.Serializable;
import java.util.Locale;
import com.clickhouse.data.ClickHouseChecker;

@Deprecated
public final class ClickHouseDefaultOption implements ClickHouseOption {

    private final String name;

    private final String key;

    private final Serializable defaultValue;

    private final Class<? extends Serializable> clazz;

    private final boolean sensitive;

    public <T extends Serializable> ClickHouseDefaultOption(String name, T defaultValue) {
        this(name, defaultValue, false);
    }

    public <T extends Serializable> ClickHouseDefaultOption(String name, T defaultValue, boolean sensitive) {
        this.name = ClickHouseChecker.nonNull(name, "name").toUpperCase(Locale.ROOT);
        this.key = name.toLowerCase(Locale.ROOT);
        this.defaultValue = ClickHouseChecker.nonNull(defaultValue, "defaultValue");
        this.clazz = defaultValue.getClass();
        this.sensitive = sensitive;
    }

    @Override
    public Serializable getDefaultValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<? extends Serializable> getValueType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSensitive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
