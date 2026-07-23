package com.clickhouse.client.api.internal;

import com.clickhouse.client.api.metrics.Metric;

public class Gauge implements Metric {

    private volatile long value;

    public Gauge(long value) {
        this.value = value;
    }

    public void set(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
