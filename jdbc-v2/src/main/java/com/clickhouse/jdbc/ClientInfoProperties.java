package com.clickhouse.jdbc;

public enum ClientInfoProperties {

    APPLICATION_NAME("ApplicationName", 255, "", "Client application name.");

    private String key;

    private int maxValue;

    private String defaultValue;

    private String description;

    ClientInfoProperties(String key, int maxValue, String defaultValue, String description) {
        this.key = key;
        this.maxValue = maxValue;
        this.defaultValue = defaultValue;
        this.description = description;
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDefaultValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
