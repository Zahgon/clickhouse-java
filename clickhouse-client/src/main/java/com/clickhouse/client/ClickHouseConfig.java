package com.clickhouse.client;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TimeZone;
import java.util.Map.Entry;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.client.config.ClickHouseDefaults;
import com.clickhouse.client.config.ClickHouseProxyType;
import com.clickhouse.client.config.ClickHouseSslMode;
import com.clickhouse.config.ClickHouseBufferingMode;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.config.ClickHouseRenameMethod;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseCompression;
import com.clickhouse.data.ClickHouseDataConfig;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseVersion;

/**
 * An immutable class holding client-specific options like
 * {@link ClickHouseCredentials} and {@link ClickHouseNodeSelector} etc.
 */
@Deprecated
public class ClickHouseConfig implements ClickHouseDataConfig {

    static final class ClientOptions {

        static final ClientOptions INSTANCE = new ClientOptions();

        final Map<String, ClickHouseOption> customOptions;

        final Map<String, ClickHouseOption> sensitiveOptions;

        private ClientOptions() {
            Map<String, ClickHouseOption> m = new LinkedHashMap<>();
            Map<String, ClickHouseOption> s = new LinkedHashMap<>();
            for (ClickHouseOption o : ClickHouseClientOption.class.getEnumConstants()) {
                if (o.isSensitive()) {
                    s.put(o.getKey(), o);
                }
            }
            try {
                for (ClickHouseClient c : ClickHouseClientBuilder.loadClients()) {
                    Class<? extends ClickHouseOption> clazz = c.getOptionClass();
                    if (clazz == null || clazz == ClickHouseClientOption.class) {
                        continue;
                    }
                    for (ClickHouseOption o : clazz.getEnumConstants()) {
                        m.put(o.getKey(), o);
                        if (o.isSensitive()) {
                            s.put(o.getKey(), o);
                        }
                    }
                }
            } catch (Exception e) {
                // ignore
            }
            customOptions = m.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(m);
            sensitiveOptions = s.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(s);
        }
    }

    private static final long serialVersionUID = 7794222888859182491L;

    static final String PARAM_OPTION = "option";

    public static final String TYPE_NAME = "Config";

    protected static final Map<ClickHouseOption, Serializable> mergeOptions(List<ClickHouseConfig> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static final ClickHouseCredentials mergeCredentials(List<ClickHouseConfig> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static final ClickHouseNodeSelector mergeNodeSelector(List<ClickHouseConfig> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static final Object mergeMetricRegistry(List<ClickHouseConfig> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<ClickHouseOption, Serializable> toClientOptions(Map<?, ?> props) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // common options optimized for read
    private final boolean async;

    private final boolean autoDiscovery;

    private final Map<String, String> customSettings;

    private final String customSocketFactory;

    private final Map<String, String> customSocketFactoryOptions;

    private final String clientName;

    private final boolean compressRequest;

    private final ClickHouseCompression compressAlgorithm;

    private final int compressLevel;

    private final boolean decompressResponse;

    private final ClickHouseCompression decompressAlgorithm;

    private final int decompressLevel;

    private final int connectionTimeout;

    private final String database;

    private final ClickHouseFormat format;

    private final int maxBufferSize;

    private final int bufferSize;

    private final int bufferQueueVariation;

    private final int readBufferSize;

    private final int writeBufferSize;

    private final int requestChunkSize;

    private final ClickHouseBufferingMode requestBuffering;

    private final ClickHouseBufferingMode responseBuffering;

    private final int maxExecutionTime;

    private final int maxMapperCache;

    private final int maxQueuedBuffers;

    private final int maxQueuedRequests;

    private final long maxResultRows;

    private final int maxThreads;

    private final String productName;

    private final int nodeCheckInterval;

    private final int failover;

    private final int retry;

    private final boolean repeatOnSessionLock;

    private final boolean reuseValueWrapper;

    private final boolean serverInfo;

    private final TimeZone serverTimeZone;

    private final ClickHouseVersion serverVersion;

    private final int sessionTimeout;

    private final boolean sessionCheck;

    private final int socketTimeout;

    private final boolean ssl;

    private final ClickHouseSslMode sslMode;

    private final String sslRootCert;

    private final String sslCert;

    private final String sslKey;

    private final String keyStoreType;

    private final String trustStore;

    private final String trustStorePassword;

    private final int transactionTimeout;

    private final boolean widenUnsignedTypes;

    private final boolean useBinaryString;

    private final boolean useBlockingQueue;

    private final boolean useCompilation;

    private final boolean useObjectsInArray;

    private final boolean useServerTimeZone;

    private final boolean useServerTimeZoneForDates;

    private final TimeZone timeZoneForDate;

    private final TimeZone useTimeZone;

    private final ClickHouseProxyType proxyType;

    private final String proxyHost;

    private final int proxyPort;

    private final String proxyUserName;

    private final char[] proxyPassword;

    // client specific options
    private final Map<ClickHouseOption, Serializable> options;

    private final ClickHouseCredentials credentials;

    private final transient Optional<Object> metricRegistry;

    // node selector - pick only interested nodes from given list
    private final ClickHouseNodeSelector nodeSelector;

    /**
     * Construct a new configuration by consolidating given ones.
     *
     * @param configs list of configuration
     */
    public ClickHouseConfig(ClickHouseConfig... configs) {
        this(configs == null || configs.length == 0 ? Collections.emptyList() : Arrays.asList(configs));
    }

    /**
     * Constructs a new configuration by consolidating given ones.
     *
     * @param configs list of configuration
     */
    public ClickHouseConfig(List<ClickHouseConfig> configs) {
        this(mergeOptions(configs), mergeCredentials(configs), mergeNodeSelector(configs), mergeMetricRegistry(configs));
    }

    /**
     * Constructs a new configuration using given options.
     *
     * @param options generic options
     */
    public ClickHouseConfig(Map<ClickHouseOption, Serializable> options) {
        this(options, null, null, null);
    }

    /**
     * Constructs a new configuration using given arguments.
     *
     * @param options        generic options
     * @param credentials    default credential
     * @param nodeSelector   node selector
     * @param metricRegistry metric registry
     */
    public ClickHouseConfig(Map<ClickHouseOption, Serializable> options, ClickHouseCredentials credentials, ClickHouseNodeSelector nodeSelector, Object metricRegistry) {
        this.options = new HashMap<>();
        if (options != null) {
            this.options.putAll(options);
        }
        this.async = (boolean) getOption(ClickHouseClientOption.ASYNC, ClickHouseDefaults.ASYNC);
        this.autoDiscovery = getBoolOption(ClickHouseClientOption.AUTO_DISCOVERY);
        this.customSettings = ClickHouseOption.toKeyValuePairs(getStrOption(ClickHouseClientOption.CUSTOM_SETTINGS));
        this.customSocketFactory = getStrOption(ClickHouseClientOption.CUSTOM_SOCKET_FACTORY);
        this.customSocketFactoryOptions = ClickHouseOption.toKeyValuePairs(getStrOption(ClickHouseClientOption.CUSTOM_SOCKET_FACTORY_OPTIONS));
        this.clientName = getStrOption(ClickHouseClientOption.CLIENT_NAME);
        this.compressRequest = getBoolOption(ClickHouseClientOption.DECOMPRESS);
        this.compressAlgorithm = getOption(ClickHouseClientOption.DECOMPRESS_ALGORITHM, ClickHouseCompression.class);
        this.compressLevel = getIntOption(ClickHouseClientOption.DECOMPRESS_LEVEL);
        this.decompressResponse = getBoolOption(ClickHouseClientOption.COMPRESS);
        this.decompressAlgorithm = getOption(ClickHouseClientOption.COMPRESS_ALGORITHM, ClickHouseCompression.class);
        this.decompressLevel = getIntOption(ClickHouseClientOption.COMPRESS_LEVEL);
        this.connectionTimeout = getIntOption(ClickHouseClientOption.CONNECTION_TIMEOUT);
        this.database = (String) getOption(ClickHouseClientOption.DATABASE, ClickHouseDefaults.DATABASE);
        this.format = (ClickHouseFormat) getOption(ClickHouseClientOption.FORMAT, ClickHouseDefaults.FORMAT);
        this.maxBufferSize = getIntOption(ClickHouseClientOption.MAX_BUFFER_SIZE);
        int size = getIntOption(ClickHouseClientOption.BUFFER_SIZE);
        this.bufferSize = Math.min(size < 1 ? DEFAULT_BUFFER_SIZE : size, this.maxBufferSize);
        size = getIntOption(ClickHouseClientOption.READ_BUFFER_SIZE);
        this.readBufferSize = Math.min(size < 1 ? this.bufferSize : size, this.maxBufferSize);
        size = getIntOption(ClickHouseClientOption.WRITE_BUFFER_SIZE);
        this.writeBufferSize = Math.min(size < 1 ? this.bufferSize : size, this.maxBufferSize);
        this.bufferQueueVariation = getIntOption(ClickHouseClientOption.BUFFER_QUEUE_VARIATION);
        int chunkSize = getIntOption(ClickHouseClientOption.REQUEST_CHUNK_SIZE);
        this.requestChunkSize = chunkSize < 1 ? this.writeBufferSize : chunkSize;
        this.requestBuffering = (ClickHouseBufferingMode) getOption(ClickHouseClientOption.REQUEST_BUFFERING, ClickHouseDefaults.BUFFERING);
        this.responseBuffering = (ClickHouseBufferingMode) getOption(ClickHouseClientOption.RESPONSE_BUFFERING, ClickHouseDefaults.BUFFERING);
        this.maxExecutionTime = getIntOption(ClickHouseClientOption.MAX_EXECUTION_TIME);
        this.maxMapperCache = getIntOption(ClickHouseClientOption.MAX_MAPPER_CACHE);
        this.maxQueuedBuffers = getIntOption(ClickHouseClientOption.MAX_QUEUED_BUFFERS);
        this.maxQueuedRequests = getIntOption(ClickHouseClientOption.MAX_QUEUED_REQUESTS);
        this.maxResultRows = getLongOption(ClickHouseClientOption.MAX_RESULT_ROWS);
        this.maxThreads = getIntOption(ClickHouseClientOption.MAX_THREADS_PER_CLIENT);
        this.productName = getStrOption(ClickHouseClientOption.PRODUCT_NAME);
        this.nodeCheckInterval = getIntOption(ClickHouseClientOption.NODE_CHECK_INTERVAL);
        this.failover = getIntOption(ClickHouseClientOption.FAILOVER);
        this.retry = getIntOption(ClickHouseClientOption.RETRY);
        this.repeatOnSessionLock = getBoolOption(ClickHouseClientOption.REPEAT_ON_SESSION_LOCK);
        this.reuseValueWrapper = getBoolOption(ClickHouseClientOption.REUSE_VALUE_WRAPPER);
        this.serverInfo = !ClickHouseChecker.isNullOrBlank(getStrOption(ClickHouseClientOption.SERVER_TIME_ZONE)) && !ClickHouseChecker.isNullOrBlank(getStrOption(ClickHouseClientOption.SERVER_VERSION));
        this.serverTimeZone = TimeZone.getTimeZone((String) getOption(ClickHouseClientOption.SERVER_TIME_ZONE, ClickHouseDefaults.SERVER_TIME_ZONE));
        this.serverVersion = ClickHouseVersion.of((String) getOption(ClickHouseClientOption.SERVER_VERSION, ClickHouseDefaults.SERVER_VERSION));
        this.sessionTimeout = getIntOption(ClickHouseClientOption.SESSION_TIMEOUT);
        this.sessionCheck = getBoolOption(ClickHouseClientOption.SESSION_CHECK);
        this.socketTimeout = getIntOption(ClickHouseClientOption.SOCKET_TIMEOUT);
        this.ssl = getBoolOption(ClickHouseClientOption.SSL);
        this.sslMode = getOption(ClickHouseClientOption.SSL_MODE, ClickHouseSslMode.class);
        this.sslRootCert = getStrOption(ClickHouseClientOption.SSL_ROOT_CERTIFICATE);
        this.sslCert = getStrOption(ClickHouseClientOption.SSL_CERTIFICATE);
        this.sslKey = getStrOption(ClickHouseClientOption.SSL_KEY);
        this.keyStoreType = getStrOption(ClickHouseClientOption.KEY_STORE_TYPE);
        this.trustStore = getStrOption(ClickHouseClientOption.TRUST_STORE);
        this.trustStorePassword = getStrOption(ClickHouseClientOption.KEY_STORE_PASSWORD);
        this.transactionTimeout = getIntOption(ClickHouseClientOption.TRANSACTION_TIMEOUT);
        this.widenUnsignedTypes = getBoolOption(ClickHouseClientOption.WIDEN_UNSIGNED_TYPES);
        this.useBinaryString = getBoolOption(ClickHouseClientOption.USE_BINARY_STRING);
        this.useBlockingQueue = getBoolOption(ClickHouseClientOption.USE_BLOCKING_QUEUE);
        this.useCompilation = getBoolOption(ClickHouseClientOption.USE_COMPILATION);
        this.useObjectsInArray = getBoolOption(ClickHouseClientOption.USE_OBJECTS_IN_ARRAYS);
        this.useServerTimeZone = getBoolOption(ClickHouseClientOption.USE_SERVER_TIME_ZONE);
        this.useServerTimeZoneForDates = getBoolOption(ClickHouseClientOption.USE_SERVER_TIME_ZONE_FOR_DATES);
        String timeZone = getStrOption(ClickHouseClientOption.USE_TIME_ZONE);
        TimeZone tz = ClickHouseChecker.isNullOrBlank(timeZone) ? TimeZone.getDefault() : TimeZone.getTimeZone(timeZone);
        this.useTimeZone = this.useServerTimeZone ? this.serverTimeZone : tz;
        this.timeZoneForDate = this.useServerTimeZoneForDates ? this.useTimeZone : null;
        if (credentials == null) {
            this.credentials = ClickHouseCredentials.fromUserAndPassword(getStrOption(ClickHouseDefaults.USER), getStrOption(ClickHouseDefaults.PASSWORD));
        } else {
            this.credentials = credentials;
        }
        this.metricRegistry = Optional.ofNullable(metricRegistry);
        this.nodeSelector = nodeSelector == null ? ClickHouseNodeSelector.EMPTY : nodeSelector;
        // select the type of proxy to use
        this.proxyType = getOption(ClickHouseClientOption.PROXY_TYPE, ClickHouseProxyType.class);
        this.proxyHost = getStrOption(ClickHouseClientOption.PROXY_HOST);
        this.proxyPort = getIntOption(ClickHouseClientOption.PROXY_PORT);
        this.proxyUserName = getStrOption(ClickHouseClientOption.PROXY_USERNAME);
        this.proxyPassword = getStrOption(ClickHouseClientOption.PROXY_PASSWORD).toCharArray();
    }

    @Override
    public boolean isAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAutoDiscovery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getCustomSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCustomSocketFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getCustomSocketFactoryOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClientName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isResponseCompressed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseCompression getResponseCompressAlgorithm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getResponseCompressLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRequestCompressed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseCompression getRequestCompressAlgorithm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRequestCompressLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getConnectionTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseFormat getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNodeCheckInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxMapperCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getBufferQueueVariation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getReadBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getWriteBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRequestChunkSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseBufferingMode getRequestBuffering() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseBufferingMode getResponseBuffering() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxExecutionTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxQueuedBuffers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxQueuedRequests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getMaxResultRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxThreadsPerClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProductName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFailover() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRetry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRepeatOnSessionLock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReuseValueWrapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasServerInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeZone getServerTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseVersion getServerVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSessionTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSessionCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSocketTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSsl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseSslMode getSslMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSslRootCert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSslCert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSslKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKeyStoreType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTrustStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTrustStorePassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTransactionTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isWidenUnsignedTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isUseBinaryString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isUseBlockingQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isUseCompilation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isUseObjectsInArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseProxyType getProxyType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProxyHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getProxyPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProxyUserName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char[] getProxyPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUseServerTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUseServerTimeZoneForDates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TimeZone getTimeZoneForDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TimeZone getUseTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final String getProductVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final String getProductRevision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final String getClientOsInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final String getClientJvmInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final String getClientUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final String getClientHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseCredentials getDefaultCredentials() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Object> getMetricRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseNodeSelector getNodeSelector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ClickHouseProtocol> getPreferredProtocols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getPreferredTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<ClickHouseOption, Serializable> getAllOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T extends Serializable> T getOption(ClickHouseOption option, Class<T> valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Serializable getOption(ClickHouseOption option, ClickHouseConfig defaultConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Serializable getOption(ClickHouseOption option, ClickHouseDefaults defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Serializable getOption(ClickHouseOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getBoolOption(ClickHouseOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIntOption(ClickHouseOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLongOption(ClickHouseOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStrOption(ClickHouseOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasOption(ClickHouseOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getReadTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getWriteTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBufferingMode getReadBufferingMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBufferingMode getWriteBufferingMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseRenameMethod getColumnRenameMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
