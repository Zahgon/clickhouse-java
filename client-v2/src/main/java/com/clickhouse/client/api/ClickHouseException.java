package com.clickhouse.client.api;

public class ClickHouseException extends RuntimeException {

    protected boolean isRetryable = false;

    protected String queryId;

    public ClickHouseException(String message) {
        super(message);
    }

    public ClickHouseException(String message, Throwable cause) {
        super(message, cause);
    }

    public ClickHouseException(String message, Throwable cause, String queryId) {
        super(message, cause);
        this.queryId = queryId;
    }

    public ClickHouseException(Throwable cause) {
        super(cause);
    }

    public boolean isRetryable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueryId(String queryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getQueryId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
