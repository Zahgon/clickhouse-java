package com.clickhouse.client.api.insert;

import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.ClientConfigProperties;
import com.clickhouse.client.api.internal.CommonSettings;
import org.apache.hc.core5.http.HttpHeaders;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.Map;

public class InsertSettings {

    private static final int DEFAULT_INPUT_STREAM_BATCH_SIZE = 8196;

    private int inputStreamCopyBufferSize;

    CommonSettings settings;

    public InsertSettings() {
        settings = new CommonSettings();
        setDefaults();
    }

    public InsertSettings(Map<String, Object> settings) {
        this.settings = new CommonSettings();
        setDefaults();
        for (Map.Entry<String, Object> entry : settings.entrySet()) {
            this.settings.setOption(entry.getKey(), entry.getValue());
        }
    }

    private InsertSettings(CommonSettings settings) {
        this.settings = settings;
        setDefaults();
    }

    private void setDefaults() {
        // Default settings, for now a very small list
        this.setInputStreamCopyBufferSize(DEFAULT_INPUT_STREAM_BATCH_SIZE);
    }

    public Object getOption(String option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings setOption(String option, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getAllSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings setDeduplicationToken(String token) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getQueryId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings setQueryId(String queryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getInputStreamCopyBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings setInputStreamCopyBufferSize(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOperationId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings setOperationId(String operationId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings setDatabase(String database) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings compressClientRequest(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings useHttpCompression(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings appCompressedData(boolean enabled, String compressionMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClientRequestEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClientCompressionEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings httpHeader(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings httpHeader(String key, Collection<String> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings httpHeaders(Map<String, String> headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings serverSetting(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings serverSetting(String name, Collection<String> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings setDBRoles(Collection<String> dbRoles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<String> getDBRoles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InsertSettings logComment(String logComment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLogComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InsertSettings merge(InsertSettings source, InsertSettings override) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNetworkTimeout(long timeout, ChronoUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getNetworkTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
