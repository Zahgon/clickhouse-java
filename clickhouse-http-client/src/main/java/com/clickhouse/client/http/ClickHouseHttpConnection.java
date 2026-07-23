package com.clickhouse.client.http;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.*;
import java.util.Map.Entry;
import com.clickhouse.client.ClickHouseClient;
import com.clickhouse.client.ClickHouseConfig;
import com.clickhouse.client.ClickHouseCredentials;
import com.clickhouse.client.ClickHouseNode;
import com.clickhouse.client.ClickHouseRequest;
import com.clickhouse.client.ClickHouseRequestManager;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.client.config.ClickHouseProxyType;
import com.clickhouse.client.http.config.ClickHouseHttpOption;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.data.ClickHouseByteUtils;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseCompression;
import com.clickhouse.data.ClickHouseExternalTable;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;
import org.apache.hc.core5.http.HttpHeaders;

@Deprecated
public abstract class ClickHouseHttpConnection implements AutoCloseable {

    private static final Logger log = LoggerFactory.getLogger(ClickHouseHttpConnection.class);

    private static final byte[] HEADER_CONTENT_DISPOSITION = "content-disposition: form-data; name=\"".getBytes(StandardCharsets.US_ASCII);

    private static final byte[] HEADER_OCTET_STREAM = "content-type: application/octet-stream\r\n".getBytes(StandardCharsets.US_ASCII);

    private static final byte[] HEADER_BINARY_ENCODING = "content-transfer-encoding: binary\r\n\r\n".getBytes(StandardCharsets.US_ASCII);

    private static final byte[] ERROR_MSG_PREFIX = "ode: ".getBytes(StandardCharsets.US_ASCII);

    private static final byte[] DOUBLE_DASH = new byte[] { '-', '-' };

    private static final byte[] END_OF_NAME = new byte[] { '"', '\r', '\n' };

    private static final byte[] LINE_PREFIX = new byte[] { '\r', '\n', '-', '-' };

    private static final byte[] LINE_SUFFIX = new byte[] { '\r', '\n' };

    private static final byte[] SUFFIX_QUERY = "query\"\r\n\r\n".getBytes(StandardCharsets.US_ASCII);

    private static final byte[] SUFFIX_FORMAT = "_format\"\r\n\r\n".getBytes(StandardCharsets.US_ASCII);

    private static final byte[] SUFFIX_STRUCTURE = "_structure\"\r\n\r\n".getBytes(StandardCharsets.US_ASCII);

    private static final byte[] SUFFIX_FILENAME = "\"; filename=\"".getBytes(StandardCharsets.US_ASCII);

    private static StringBuilder appendQueryParameter(StringBuilder builder, String key, String value) {
        return builder.append(urlEncode(key, StandardCharsets.UTF_8)).append('=').append(urlEncode(value, StandardCharsets.UTF_8)).append('&');
    }

    static String urlEncode(String str, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String buildQueryParams(ClickHouseRequest<?> request, Map<String, Serializable> additionalParams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Settings that are processed by the client and appropriate parameters are set
    private static final HashSet<String> processedSettings = new HashSet<>(Arrays.asList("_set_roles_stmt", ClickHouseClientOption.MAX_RESULT_ROWS.getKey()));

    static String buildUrl(String baseUrl, ClickHouseRequest<?> request, Map<String, Serializable> additionalParams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Map<String, String> createDefaultHeaders(ClickHouseConfig config, ClickHouseNode server, String userAgent, String referer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Proxy getProxy(ClickHouseConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String getProxyAuth(ClickHouseConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String parseErrorFromException(String errorCode, String serverName, IOException e, byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void postData(ClickHouseConfig config, byte[] boundary, String sql, ClickHouseInputStream data, List<ClickHouseExternalTable> tables, OutputStream requestStream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final ClickHouseNode server;

    protected final ClickHouseRequestManager rm;

    protected final ClickHouseConfig config;

    protected final Map<String, String> defaultHeaders;

    protected final String url;

    protected ClickHouseHttpConnection(ClickHouseNode server, ClickHouseRequest<?> request, Map<String, Serializable> additionalParams) {
        if (server == null || request == null) {
            throw new IllegalArgumentException("Non-null server and request are required");
        }
        this.server = server;
        this.rm = request.getManager();
        ClickHouseConfig c = request.getConfig();
        this.config = c;
        this.defaultHeaders = Collections.unmodifiableMap(createDefaultHeaders(c, server, getUserAgent(), ClickHouseHttpClient.getReferer(config)));
        this.url = buildUrl(server.getBaseUri(), request, additionalParams);
        log.debug("url [%s]", this.url);
    }

    protected void closeQuietly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getBaseUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getDefaultUserAgent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final String getUserAgent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, String> mergeHeaders(Map<String, String> requestHeaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Posts query and data to server.
     *
     * @param query           non-blank query
     * @param config          non-null configuration
     * @param data            optionally input stream for batch updating
     * @param tables          optionally external tables for query
     * @param output          optionally output stream
     * @param url             optionally url
     * @param headers         optionally request headers
     * @param postCloseAction optionally post action
     * @return response
     * @throws IOException when error occured posting request and/or server failed
     *                     to respond
     */
    protected abstract ClickHouseHttpResponse post(ClickHouseConfig config, String query, ClickHouseInputStream data, List<ClickHouseExternalTable> tables, ClickHouseOutputStream output, String url, Map<String, String> headers, Runnable postCloseAction) throws IOException;

    protected boolean isReusable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sends a request to {@code <baseUrl>/ping} for liveness detection.
     *
     * @param timeout timeout in millisecond
     * @return true if server responded {@code Ok.}; false otherwise
     */
    public abstract boolean ping(int timeout);

    public ClickHouseHttpResponse update(String query) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseHttpResponse update(String query, Map<String, String> headers) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseHttpResponse update(String query, ClickHouseInputStream data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseHttpResponse update(String query, ClickHouseInputStream data, Map<String, String> headers) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseHttpResponse query(String query) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseHttpResponse query(String query, Map<String, String> headers) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseHttpResponse query(String query, List<ClickHouseExternalTable> tables) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseHttpResponse query(String query, List<ClickHouseExternalTable> tables, Map<String, String> headers) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
