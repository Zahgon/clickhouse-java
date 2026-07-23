package com.clickhouse.client.api.internal;

import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.ClientConfigProperties;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Class representing very common logic across all setting objects
 * like setting database, getting option
 */
public class CommonSettings {

    private String operationId;

    private String logComment;

    protected Map<String, Object> settings;

    public CommonSettings() {
        settings = new HashMap<>();
    }

    public Object getOption(String option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getOption(String option, Object defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasOption(String option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings setOption(String option, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings resetOption(String option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getAllSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getQueryId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings setQueryId(String queryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOperationId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings setOperationId(String operationId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings setDatabase(String database) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings httpHeader(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings httpHeader(String key, Collection<String> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings httpHeaders(Map<String, String> headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings serverSetting(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings serverSetting(String name, Collection<String> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings setDBRoles(Collection<String> dbRoles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<String> getDBRoles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings logComment(String logComment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLogComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNetworkTimeout(long timeout, ChronoUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getNetworkTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommonSettings copyAndMerge(CommonSettings override) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
