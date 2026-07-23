package com.clickhouse.client.api.internal;

import com.clickhouse.client.api.metrics.ClientMetrics;
import java.util.HashMap;
import java.util.Map;

public class ClientStatisticsHolder {

    private final Map<String, StopWatch> stopWatches = new HashMap<>();

    public void start(ClientMetrics metric) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void start(String spanName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StopWatch stop(ClientMetrics metric) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StopWatch stop(String spanName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getElapsedTime(String spanName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, StopWatch> getStopWatches() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
