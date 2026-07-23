package com.clickhouse.client.api;

import com.clickhouse.client.api.command.CommandResponse;
import com.clickhouse.client.api.command.CommandSettings;
import com.clickhouse.client.api.data_formats.ClickHouseBinaryFormatReader;
import com.clickhouse.client.api.data_formats.NativeFormatReader;
import com.clickhouse.client.api.data_formats.RowBinaryFormatReader;
import com.clickhouse.client.api.data_formats.RowBinaryWithNamesAndTypesFormatReader;
import com.clickhouse.client.api.data_formats.RowBinaryWithNamesFormatReader;
import com.clickhouse.client.api.data_formats.internal.BinaryStreamReader;
import com.clickhouse.client.api.data_formats.internal.MapBackedRecord;
import com.clickhouse.client.api.data_formats.internal.ProcessParser;
import com.clickhouse.client.api.enums.Protocol;
import com.clickhouse.client.api.enums.ProxyType;
import com.clickhouse.client.api.http.ClickHouseHttpProto;
import com.clickhouse.client.api.insert.InsertResponse;
import com.clickhouse.client.api.insert.InsertSettings;
import com.clickhouse.client.api.internal.ClientStatisticsHolder;
import com.clickhouse.client.api.internal.HttpAPIClientHelper;
import com.clickhouse.client.api.internal.MapUtils;
import com.clickhouse.client.api.internal.TableSchemaParser;
import com.clickhouse.client.api.internal.ValidationUtils;
import com.clickhouse.client.api.metadata.ColumnToMethodMatchingStrategy;
import com.clickhouse.client.api.metadata.DefaultColumnToMethodMatchingStrategy;
import com.clickhouse.client.api.metadata.TableSchema;
import com.clickhouse.client.api.metrics.ClientMetrics;
import com.clickhouse.client.api.metrics.OperationMetrics;
import com.clickhouse.client.api.query.GenericRecord;
import com.clickhouse.client.api.query.QueryResponse;
import com.clickhouse.client.api.query.QuerySettings;
import com.clickhouse.client.api.query.Records;
import com.clickhouse.client.api.serde.DataSerializationException;
import com.clickhouse.client.api.serde.POJOFieldDeserializer;
import com.clickhouse.client.api.serde.POJOFieldSerializer;
import com.clickhouse.client.api.serde.POJOSerDe;
import com.clickhouse.client.api.transport.Endpoint;
import com.clickhouse.client.api.transport.HttpEndpoint;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.ClickHouseFormat;
import com.google.common.collect.ImmutableList;
import net.jpountz.lz4.LZ4Factory;
import org.apache.hc.core5.concurrent.DefaultThreadFactory;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.Header;
import org.apache.hc.core5.http.HttpHeaders;
import org.apache.hc.core5.http.HttpStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * <p>Client is the starting point for all interactions with ClickHouse. </p>
 *
 * <p>{@link Builder} is designed to construct a client object with required configuration:</p>
 * {@code
 *
 *  Client client = new Client.Builder()
 *        .addEndpoint(Protocol.HTTP, node.getHost(), node.getPort())
 *        .addUsername("default")
 *        .build();
 *  }
 *
 * <p>When client object is created any operation method can be called on it:</p>
 * {@code
 *
 *  if (client.ping()) {
 *      QuerySettings settings = new QuerySettings().setFormat(ClickHouseFormat.RowBinaryWithNamesAndTypes);
 *      try (QueryResponse response = client.query("SELECT * FROM " + table, settings).get(10, TimeUnit.SECONDS)) {
 *          ...
 *      }
 *  }
 * }
 *
 * <p>Client is thread-safe. It uses exclusive set of object to perform an operation.</p>
 */
public class Client implements AutoCloseable {

    private static final Logger LOG = LoggerFactory.getLogger(Client.class);

    private HttpAPIClientHelper httpClientHelper = null;

    private final List<Endpoint> endpoints;

    private final Map<String, Object> configuration;

    private final Map<String, String> readOnlyConfig;

    private final POJOSerDe pojoSerDe;

    private final ExecutorService sharedOperationExecutor;

    private final boolean isSharedOpExecutorOwned;

    private final Map<String, ClientStatisticsHolder> globalClientStats = new ConcurrentHashMap<>();

    private final Map<String, TableSchema> tableSchemaCache = new ConcurrentHashMap<>();

    private final Map<String, Boolean> tableSchemaHasDefaults = new ConcurrentHashMap<>();

    private final Map<ClickHouseDataType, Class<?>> typeHintMapping;

    // Server context
    private String dbUser;

    private String serverVersion;

    private final Object metricsRegistry;

    private final int retries;

    private LZ4Factory lz4Factory = null;

    private final Supplier<String> queryIdGenerator;

    private Client(Collection<Endpoint> endpoints, Map<String, String> configuration, ExecutorService sharedOperationExecutor, ColumnToMethodMatchingStrategy columnToMethodMatchingStrategy, Object metricsRegistry, Supplier<String> queryIdGenerator) {
        this.configuration = ClientConfigProperties.parseConfigMap(configuration);
        this.readOnlyConfig = Collections.unmodifiableMap(configuration);
        this.metricsRegistry = metricsRegistry;
        this.queryIdGenerator = queryIdGenerator;
        // Serialization
        this.pojoSerDe = new POJOSerDe(columnToMethodMatchingStrategy);
        // Operation Execution
        boolean isAsyncEnabled = ClientConfigProperties.ASYNC_OPERATIONS.getOrDefault(this.configuration);
        if (isAsyncEnabled && sharedOperationExecutor == null) {
            this.isSharedOpExecutorOwned = true;
            this.sharedOperationExecutor = Executors.newCachedThreadPool(new DefaultThreadFactory("chc-operation"));
        } else {
            this.isSharedOpExecutorOwned = false;
            this.sharedOperationExecutor = sharedOperationExecutor;
        }
        // Transport
        ImmutableList.Builder<Endpoint> tmpEndpoints = ImmutableList.builder();
        boolean initSslContext = false;
        for (Endpoint ep : endpoints) {
            if (ep instanceof HttpEndpoint) {
                HttpEndpoint httpEndpoint = (HttpEndpoint) ep;
                if (httpEndpoint.isSecure()) {
                    initSslContext = true;
                }
                LOG.debug("Adding endpoint: {}", httpEndpoint);
                tmpEndpoints.add(httpEndpoint);
            } else {
                throw new ClientException("Unsupported endpoint type: " + ep.getClass().getName());
            }
        }
        this.endpoints = tmpEndpoints.build();
        String retry = configuration.get(ClientConfigProperties.RETRY_ON_FAILURE.getKey());
        this.retries = retry == null ? 0 : Integer.parseInt(retry);
        boolean useNativeCompression = !MapUtils.getFlag(configuration, ClientConfigProperties.DISABLE_NATIVE_COMPRESSION.getKey(), false);
        if (useNativeCompression) {
            this.lz4Factory = LZ4Factory.fastestInstance();
        } else {
            this.lz4Factory = LZ4Factory.fastestJavaInstance();
        }
        this.httpClientHelper = new HttpAPIClientHelper(this.configuration, metricsRegistry, initSslContext, lz4Factory);
        this.serverVersion = configuration.getOrDefault(ClientConfigProperties.SERVER_VERSION.getKey(), "unknown");
        this.dbUser = configuration.getOrDefault(ClientConfigProperties.USER.getKey(), ClientConfigProperties.USER.getDefObjVal());
        this.typeHintMapping = (Map<ClickHouseDataType, Class<?>>) this.configuration.get(ClientConfigProperties.TYPE_HINT_MAPPING.getKey());
    }

    public void loadServerInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDefaultDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private Set<Endpoint> endpoints;

        // Read-only configuration
        private Map<String, String> configuration;

        private ExecutorService sharedOperationExecutor = null;

        private ColumnToMethodMatchingStrategy columnToMethodMatchingStrategy;

        private Object metricRegistry = null;

        private Supplier<String> queryIdGenerator;

        public Builder() {
            this.endpoints = new HashSet<>();
            this.configuration = new HashMap<>();
            for (ClientConfigProperties p : ClientConfigProperties.values()) {
                if (p.getDefaultValue() != null) {
                    this.configuration.put(p.getKey(), p.getDefaultValue());
                }
            }
            allowBinaryReaderToReuseBuffers(false);
            columnToMethodMatchingStrategy = DefaultColumnToMethodMatchingStrategy.INSTANCE;
        }

        public Builder addEndpoint(String endpoint) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addEndpoint(Protocol protocol, String host, int port, boolean secure) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addEndpoint(Protocol protocol, String host, int port, boolean secure, String basePath) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setOption(String key, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setUsername(String username) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setPassword(String password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setAccessToken(String accessToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder useSSLAuthentication(boolean useSSLAuthentication) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder enableConnectionPool(boolean enable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setConnectTimeout(long timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setConnectTimeout(long timeout, ChronoUnit unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setConnectionRequestTimeout(long timeout, ChronoUnit unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setMaxConnections(int maxConnections) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setConnectionTTL(long timeout, ChronoUnit unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setKeepAliveTimeout(long timeout, ChronoUnit unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setConnectionReuseStrategy(ConnectionReuseStrategy strategy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // SOCKET SETTINGS
        public Builder setSocketTimeout(long timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSocketTimeout(long timeout, ChronoUnit unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSocketRcvbuf(long size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSocketSndbuf(long size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSocketReuseAddress(boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSocketKeepAlive(boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSocketTcpNodelay(boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSocketLinger(int secondsToWait) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder compressServerResponse(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder compressClientRequest(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder useHttpCompression(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder appCompressedData(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setLZ4UncompressedBufferSize(int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder disableNativeCompression(boolean disable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setDefaultDatabase(String database) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addProxy(ProxyType type, String host, int port) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setProxyCredentials(String user, String pass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setExecutionTimeout(long timeout, ChronoUnit timeUnit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setHttpCookiesEnabled(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSSLTrustStore(String path) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSSLTrustStorePassword(String password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSSLTrustStoreType(String type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setRootCertificate(String path) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setClientCertificate(String path) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setClientKey(String path) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder useServerTimeZone(boolean useServerTimeZone) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder useTimeZone(String timeZone) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setServerTimeZone(String timeZone) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder useAsyncRequests(boolean async) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSharedOperationExecutor(ExecutorService executorService) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setClientNetworkBufferSize(int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder retryOnFailures(ClientFaultCause... causes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setMaxRetries(int maxRetries) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder allowBinaryReaderToReuseBuffers(boolean reuse) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder httpHeader(String key, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder httpHeader(String key, Collection<String> values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder httpHeaders(Map<String, String> headers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder serverSetting(String name, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder serverSetting(String name, Collection<String> values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder columnToMethodMatchingStrategy(ColumnToMethodMatchingStrategy strategy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder useHTTPBasicAuth(boolean useBasicAuth) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setClientName(String clientName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setOptions(Map<String, String> options) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder useBearerTokenAuth(String bearerToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder registerClientMetrics(Object registry, String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setServerVersion(String serverVersion) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder typeHintMapping(Map<ClickHouseDataType, Class<?>> typeHintMapping) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder sslSocketSNI(String sni) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder useHttpFormDataForQuery(boolean enable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setQueryIdGenerator(Supplier<String> supplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Client build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public boolean ping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean ping(long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void register(Class<?> clazz, TableSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<InsertResponse> insert(String tableName, List<?> data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<InsertResponse> insert(String tableName, List<?> data, InsertSettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<InsertResponse> insert(String tableName, InputStream data, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<InsertResponse> insert(String tableName, List<String> columnNames, InputStream data, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<InsertResponse> insert(String tableName, InputStream data, ClickHouseFormat format, InsertSettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<InsertResponse> insert(String tableName, List<String> columnNames, InputStream data, ClickHouseFormat format, InsertSettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<InsertResponse> insert(String tableName, DataStreamWriter writer, ClickHouseFormat format, InsertSettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<InsertResponse> insert(String tableName, List<String> columnNames, DataStreamWriter writer, ClickHouseFormat format, InsertSettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<QueryResponse> query(String sqlQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<QueryResponse> query(String sqlQuery, QuerySettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<QueryResponse> query(String sqlQuery, Map<String, Object> queryParams, QuerySettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<QueryResponse> query(String sqlQuery, Map<String, Object> queryParams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Records> queryRecords(String sqlQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Records> queryRecords(String sqlQuery, QuerySettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Records> queryRecords(String sqlQuery, Map<String, Object> params, QuerySettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Records> queryRecords(String sqlQuery, Map<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GenericRecord> queryAll(String sqlQuery, Map<String, Object> params, QuerySettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GenericRecord> queryAll(String sqlQuery, QuerySettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GenericRecord> queryAll(String sqlQuery, Map<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GenericRecord> queryAll(String sqlQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> List<T> queryAll(String sqlQuery, Class<T> clazz, TableSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T> List<T> queryAll(String sqlQuery, Class<T> clazz, TableSchema schema, Supplier<T> allocator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableSchema getTableSchema(String table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableSchema getTableSchema(String table, String database) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableSchema getTableSchemaFromQuery(String sql) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableSchema getTableSchemaFromQuery(String sql, Map<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TableSchema getTableSchemaImpl(String describeQuery, String name, String originalQuery, String database, Map<String, Object> queryParams) {
        int operationTimeout = getOperationTimeout();
        QuerySettings settings = new QuerySettings().setDatabase(database);
        try (QueryResponse response = operationTimeout == 0 ? query(describeQuery, queryParams, settings).get() : query(describeQuery, queryParams, settings).get(getOperationTimeout(), TimeUnit.SECONDS)) {
            return TableSchemaParser.readTSKV(response.getInputStream(), name, originalQuery, database);
        } catch (TimeoutException e) {
            throw new ClientException("Operation has likely timed out after " + getOperationTimeout() + " seconds.", e);
        } catch (ExecutionException e) {
            throw new ClientException("Failed to get table schema", e.getCause());
        } catch (ServerException e) {
            throw e;
        } catch (Exception e) {
            throw new ClientException("Failed to get table schema", e);
        }
    }

    public CompletableFuture<CommandResponse> execute(String sql, CommandSettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<CommandResponse> execute(String sql, Map<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<CommandResponse> execute(String sql, Map<String, Object> params, CommandSettings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<CommandResponse> execute(String sql) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseBinaryFormatReader newBinaryFormatReader(QueryResponse response, TableSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseBinaryFormatReader newBinaryFormatReader(QueryResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String registerOperationMetrics() {
        String operationId = UUID.randomUUID().toString();
        globalClientStats.put(operationId, new ClientStatisticsHolder());
        return operationId;
    }

    private <T> CompletableFuture<T> runAsyncOperation(Supplier<T> resultSupplier, Map<String, Object> requestSettings) {
        boolean isAsync = MapUtils.getFlag(requestSettings, configuration, ClientConfigProperties.ASYNC_OPERATIONS.getKey());
        if (isAsync) {
            return sharedOperationExecutor == null ? CompletableFuture.supplyAsync(resultSupplier) : CompletableFuture.supplyAsync(resultSupplier, sharedOperationExecutor);
        }
        return CompletableFuture.completedFuture(resultSupplier.get());
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getOperationTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns unmodifiable set of endpoints.
     * @return - set of endpoints
     * @deprecated
     */
    @Deprecated
    public Set<String> getEndpoints() {
        return endpoints.stream().map(endpoint -> endpoint.getURI().toString()).collect(Collectors.toSet());
    }

    public String getUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getServerVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getServerTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClientVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDBRoles(Collection<String> dbRoles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateClientName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final String clientVersion = ClickHouseClientOption.readVersionFromResource("client-v2-version.properties");

    public static final String CLIENT_USER_AGENT = "clickhouse-java-v2/";

    private Collection<String> unmodifiableDbRolesView = Collections.emptyList();

    public Collection<String> getDBRoles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateBearerToken(String bearer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Endpoint getNextAliveNode() {
        return endpoints.get(0);
    }

    public static final String VALUES_LIST_DELIMITER = ",";

    /**
     * Produces a merge of operation and client settings.
     * Operation settings override client settings
     * @param opSettings - operation settings
     * @return request settings - merged client and operation settings
     */
    private Map<String, Object> buildRequestSettings(Map<String, Object> opSettings) {
        Map<String, Object> requestSettings = new HashMap<>();
        requestSettings.putAll(configuration);
        requestSettings.putAll(opSettings);
        return requestSettings;
    }

    private Duration durationSince(long sinceNanos) {
        return Duration.ofNanos(System.nanoTime() - sinceNanos);
    }

    private String requestExMsg(String operation, int attempt, long operationDuration, String queryId) {
        return operation + " request failed (attempt: " + attempt + ", duration: " + operationDuration + "ms, queryId: " + queryId + ")";
    }
}
