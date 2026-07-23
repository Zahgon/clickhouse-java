package com.clickhouse.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TimeZone;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.client.config.ClickHouseDefaults;
import com.clickhouse.client.config.ClickHouseSslMode;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.data.ClickHouseVersion;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;

/**
 * This class depicts a ClickHouse server, essentially a combination of host,
 * port and protocol, for client to connect.
 */
@Deprecated
public class ClickHouseNode implements Function<ClickHouseNodeSelector, ClickHouseNode>, Serializable {

    /**
     * Node status.
     */
    public enum Status {

        /**
         * Healthy status.
         */
        HEALTHY,
        /**
         * Managed status.
         */
        MANAGED,
        /**
         * Faulty status.
         */
        FAULTY,
        /**
         * Standalone status.
         */
        STANDALONE
    }

    /**
     * Mutable and non-thread safe builder.
     */
    public static class Builder {

        protected String host;

        protected ClickHouseProtocol protocol;

        protected Integer port;

        protected ClickHouseCredentials credentials;

        protected final Map<String, String> options;

        // label is more expressive, but is slow for comparison
        protected final Set<String> tags;

        /**
         * Default constructor.
         */
        protected Builder() {
            this.host = null;
            this.protocol = null;
            this.port = null;
            this.credentials = null;
            this.options = new LinkedHashMap<>();
            this.tags = new LinkedHashSet<>();
        }

        protected String getHost() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected ClickHouseProtocol getProtocol() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected int getPort() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected ClickHouseCredentials getCredentials() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected Map<String, String> getOptions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected Set<String> getTags() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder cluster(String cluster) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder host(String host) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder port(Integer port) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder port(ClickHouseProtocol protocol) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder port(ClickHouseProtocol protocol, Integer port) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder address(InetSocketAddress address) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder address(ClickHouseProtocol protocol, InetSocketAddress address) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder database(String database) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder credentials(ClickHouseCredentials credentials) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addOption(String option, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder removeOption(String option) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder options(Map<String, String> options) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addTag(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder removeTag(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder tags(String tag, String... more) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder tags(Collection<String> tags) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder replica(Integer num) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder shard(Integer num, Integer weight) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder weight(Integer weight) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder timeZone(String tz) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder timeZone(TimeZone tz) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder version(String version) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder version(ClickHouseVersion version) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ClickHouseNode build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final Logger log = LoggerFactory.getLogger(ClickHouseNode.class);

    private static final long serialVersionUID = 8342604784121795372L;

    private static final Map<String, URI> cache = Collections.synchronizedMap(new WeakHashMap<>());

    static final ClickHouseNode DEFAULT = new ClickHouseNode("localhost", ClickHouseProtocol.ANY, 0, null, null, null);

    static final int MAX_PORT_NUM = 65535;

    static final int MIN_PORT_NUM = 0;

    static final String PARAM_CLUSTER = "cluster";

    static final String PARAM_SHARD_NUM = "shard_num";

    static final String PARAM_SHARD_WEIGHT = "shard_weight";

    static final String PARAM_REPLICA_NUM = "replica_num";

    static final String PARAM_WEIGHT = "weight";

    static final int DEFAULT_SHARD_NUM = 0;

    static final int DEFAULT_SHARD_WEIGHT = 0;

    static final int DEFAULT_REPLICA_NUM = 0;

    static final int DEFAULT_WEIGHT = 1;

    public static final String SCHEME_DELIMITER = "://";

    static int extract(String scheme, int port, ClickHouseProtocol protocol, Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseCredentials extract(String rawUserInfo, Map<String, String> params, ClickHouseCredentials defaultCredentials) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static URI normalize(String uri, ClickHouseProtocol defaultProtocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void parseDatabase(String path, Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void parseTags(String fragment, Set<String> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseNode probe(String host, int port, ClickHouseSslMode mode, String rootCaFile, String certFile, String keyFile, int timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseNode probe(String host, int port, int timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String value(String value, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int value(String value, int defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(ClickHouseNode base) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseNode of(String host, ClickHouseProtocol protocol, int port, String database, String... tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseNode of(String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseNode of(String uri, Map<?, ?> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseNode of(String uri, ClickHouseNode template) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseNode of(URI uri, ClickHouseNode template) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final String host;

    private final ClickHouseProtocol protocol;

    private final int port;

    private final ClickHouseCredentials credentials;

    private final Map<String, String> options;

    private final Set<String> tags;

    // cluster-specific properties
    private final String cluster;

    private final int replicaNum;

    private final int shardNum;

    private final int shardWeight;

    private final int weight;

    // cache
    private final String baseUri;

    /**
     * Last update time in milliseconds.
     */
    protected final AtomicLong lastUpdateTime;

    // TODO: metrics
    // consolidated copy of credentials, options and tags
    protected final ClickHouseConfig config;

    protected final AtomicReference<ClickHouseNodeManager> manager;

    protected ClickHouseNode(Builder builder) {
        this(ClickHouseChecker.nonNull(builder, "builder").getHost(), builder.getProtocol(), builder.getPort(), builder.getCredentials(), builder.getOptions(), builder.getTags());
    }

    protected ClickHouseNode(String host, ClickHouseProtocol protocol, int port, ClickHouseCredentials credentials, Map<String, String> options, Set<String> tags) {
        this.host = ClickHouseChecker.nonEmpty(host, "Host");
        this.protocol = protocol != null ? protocol : ClickHouseProtocol.ANY;
        this.port = port < MIN_PORT_NUM || port > MAX_PORT_NUM ? this.protocol.getDefaultPort() : port;
        this.credentials = credentials;
        if (options != null && !options.isEmpty()) {
            Map<String, String> map = new LinkedHashMap<>(options);
            this.cluster = value(map.remove(PARAM_CLUSTER), "");
            this.replicaNum = value(map.remove(PARAM_REPLICA_NUM), DEFAULT_REPLICA_NUM);
            this.shardNum = value(map.remove(PARAM_SHARD_NUM), DEFAULT_SHARD_NUM);
            this.shardWeight = value(map.remove(PARAM_SHARD_WEIGHT), DEFAULT_SHARD_WEIGHT);
            this.weight = value(map.remove(PARAM_WEIGHT), DEFAULT_WEIGHT);
            this.options = map.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(map);
        } else {
            this.cluster = "";
            this.replicaNum = DEFAULT_REPLICA_NUM;
            this.shardNum = DEFAULT_SHARD_NUM;
            this.shardWeight = DEFAULT_SHARD_WEIGHT;
            this.weight = DEFAULT_WEIGHT;
            this.options = Collections.emptyMap();
        }
        this.lastUpdateTime = new AtomicLong(0L);
        this.tags = tags == null || tags.isEmpty() ? Collections.emptySet() : Collections.unmodifiableSet(new LinkedHashSet<>(tags));
        this.config = new ClickHouseConfig(ClickHouseConfig.toClientOptions(options), credentials, null, null);
        this.manager = new AtomicReference<>(null);
        StringBuilder builder = new StringBuilder().append(this.protocol.name().toLowerCase(Locale.ROOT));
        if (config.isSsl()) {
            builder.append('s');
        }
        builder.append(SCHEME_DELIMITER);
        builder.append(host).append(':').append(port).append('/');
        this.baseUri = builder.toString();
    }

    protected ClickHouseNode probe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseNode setManager(ClickHouseNodeManager m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InetSocketAddress getAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBaseUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseConfig getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ClickHouseCredentials> getCredentials() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseCredentials getCredentials(ClickHouseConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabase(ClickHouseConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<TimeZone> getTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeZone getTimeZone(ClickHouseConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ClickHouseVersion> getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseVersion getVersion(ClickHouseConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCluster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseProtocol getProtocol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasPreferredDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isManaged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStandalone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSameEndpoint(ClickHouseNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update(Status status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseNode apply(ClickHouseNodeSelector t) {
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
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URI toUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URI toUri(String schemePrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
