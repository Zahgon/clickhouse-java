package com.clickhouse.client.api.query;

import com.clickhouse.client.api.ClientConfigProperties;
import com.clickhouse.client.api.ClientException;
import com.clickhouse.client.api.http.ClickHouseHttpProto;
import com.clickhouse.client.api.metrics.OperationMetrics;
import com.clickhouse.client.api.metrics.ServerMetrics;
import com.clickhouse.data.ClickHouseFormat;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.Header;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.TimeZone;

/**
 * Response class provides interface to input stream of response data.
 * <br/>
 * It is used to read data from ClickHouse server.
 * It is used to get response metadata like errors, warnings, etc.
 * <p>
 * This class is for the following user cases:
 * <ul>
 *     <li>Full read. User does conversion from record to custom object</li>
 *     <li>Full read. No conversion to custom object. List of generic records is returned. </li>
 *     <li>Iterative read. One record is returned at a time</li>
 * </ul>
 */
public class QueryResponse implements AutoCloseable {

    private final ClickHouseFormat format;

    private QuerySettings settings;

    private OperationMetrics operationMetrics;

    private ClassicHttpResponse httpResponse;

    private final Map<String, String> responseHeaders;

    public QueryResponse(ClassicHttpResponse response, ClickHouseFormat format, QuerySettings settings, OperationMetrics operationMetrics) {
        this(response, format, settings, operationMetrics, Collections.emptyMap());
    }

    public QueryResponse(ClassicHttpResponse response, ClickHouseFormat format, QuerySettings settings, OperationMetrics operationMetrics, Map<String, String> responseHeaders) {
        this.httpResponse = response;
        this.format = format;
        this.operationMetrics = operationMetrics;
        this.settings = settings;
        this.responseHeaders = responseHeaders;
        Header tzHeader = response.getFirstHeader(ClickHouseHttpProto.HEADER_TIMEZONE);
        if (tzHeader != null) {
            try {
                this.settings.setOption(ClientConfigProperties.SERVER_TIMEZONE.getKey(), TimeZone.getTimeZone(tzHeader.getValue()));
            } catch (Exception e) {
                throw new ClientException("Failed to parse server timezone", e);
            }
        }
    }

    public InputStream getInputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseFormat getFormat() {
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

    public long getTotalRowsToRead() {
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

    public TimeZone getTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuerySettings getSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
