package com.clickhouse.client.api.internal;

import com.clickhouse.client.api.metrics.Metric;
import java.util.concurrent.TimeUnit;

public class StopWatch implements Metric {

    long elapsedNanoTime = 0;

    long startNanoTime;

    public StopWatch() {
        // do nothing
    }

    public StopWatch(long startNanoTime) {
        this.startNanoTime = startNanoTime;
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getElapsedTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getElapsedNanos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
