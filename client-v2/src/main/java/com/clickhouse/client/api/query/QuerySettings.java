package com.clickhouse.client.api.query;

import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.ClientConfigProperties;
import com.clickhouse.client.api.internal.CommonSettings;
import com.clickhouse.client.api.internal.ServerSettings;
import com.clickhouse.client.api.internal.ValidationUtils;
import com.clickhouse.data.ClickHouseFormat;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.Map;
import java.util.TimeZone;

/**
 * <p>Query settings class represents a set of settings that can be used to customize query execution.</p>
 */
public class QuerySettings {

    public static final int MINIMAL_READ_BUFFER_SIZE = 8192;

    private final CommonSettings settings;

    public QuerySettings(Map<String, Object> settings) {
        this.settings = new CommonSettings();
        for (Map.Entry<String, Object> entry : settings.entrySet()) {
            this.settings.setOption(entry.getKey(), entry.getValue());
        }
    }

    public QuerySettings() {
        this.settings = new CommonSettings();
    }

    private QuerySettings(CommonSettings settings) {
        this.settings = settings;
    }

    public QuerySettings setOption(String option, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings resetOption(String option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getOption(String option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getAllSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings setQueryId(String queryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getQueryId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings setReadBufferSize(Integer size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getReadBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings setFormat(ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseFormat getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings setMaxExecutionTime(Integer maxExecutionTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxExecutionTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings setDatabase(String database) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings waitEndOfQuery(Boolean waitEndOfQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings setUseServerTimeZone(Boolean useServerTimeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getUseServerTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings setUseTimeZone(String timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeZone getServerTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings httpHeader(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings httpHeader(String key, Collection<String> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings httpHeaders(Map<String, String> headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings serverSetting(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings serverSetting(String name, Collection<String> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings setDBRoles(Collection<String> dbRoles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<String> getDBRoles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings logComment(String logComment) {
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

    public static QuerySettings merge(QuerySettings source, QuerySettings override) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
