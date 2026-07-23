package com.clickhouse.client.api.insert;

import com.clickhouse.client.api.http.ClickHouseHttpProto;
import com.clickhouse.client.api.metrics.OperationMetrics;
import com.clickhouse.client.api.metrics.ServerMetrics;
import java.util.Collections;
import java.util.Map;

public class InsertResponse implements AutoCloseable {

    private OperationMetrics operationMetrics;

    private final Map<String, String> responseHeaders;

    public InsertResponse(OperationMetrics metrics) {
        this(metrics, Collections.emptyMap());
    }

    public InsertResponse(OperationMetrics metrics, Map<String, String> responseHeaders) {
        this.operationMetrics = metrics;
        this.responseHeaders = responseHeaders;
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OperationMetrics getMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getReadRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getReadBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getWrittenRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getWrittenBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getServerTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getResultRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getQueryId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getServerDisplayName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getResponseHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
