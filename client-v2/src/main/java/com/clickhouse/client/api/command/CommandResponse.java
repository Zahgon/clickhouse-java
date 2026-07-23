package com.clickhouse.client.api.command;

import com.clickhouse.client.api.ClientException;
import com.clickhouse.client.api.metrics.OperationMetrics;
import com.clickhouse.client.api.metrics.ServerMetrics;
import com.clickhouse.client.api.query.QueryResponse;
import java.util.Map;

public class CommandResponse implements AutoCloseable {

    private final QueryResponse response;

    public CommandResponse(QueryResponse response) {
        this.response = response;
        try {
            response.close();
        } catch (Exception e) {
            throw new ClientException("Failed to close underlying resource", e);
        }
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

    public String getServerDisplayName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getResponseHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
