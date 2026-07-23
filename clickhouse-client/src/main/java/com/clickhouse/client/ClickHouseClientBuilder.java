package com.clickhouse.client;

import java.io.Serializable;
import java.io.UncheckedIOException;
import java.net.ConnectException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import com.clickhouse.client.ClickHouseNode.Status;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;

/**
 * Builder class for creating {@link ClickHouseClient}. Please use
 * {@link ClickHouseClient#builder()} for instantiation, and avoid
 * multi-threading as it's NOT thread-safe.
 */
@Deprecated
public class ClickHouseClientBuilder {

    /**
     * Dummy client which is only used by {@link Agent}.
     */
    static class DummyClient implements ClickHouseClient {

        static final ClickHouseConfig DEFAULT_CONFIG = new ClickHouseConfig();

        private final ClickHouseConfig config;

        DummyClient() {
            this(null);
        }

        DummyClient(ClickHouseConfig config) {
            this.config = config != null ? config : DEFAULT_CONFIG;
        }

        @Override
        public boolean accept(ClickHouseProtocol protocol) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public CompletableFuture<ClickHouseResponse> execute(ClickHouseRequest<?> request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseConfig getConfig() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean ping(ClickHouseNode server, int timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Thread-safe wrapper of {@link ClickHouseClient} for collecting metrics and
     * fail-over.
     */
    static final class Agent implements ClickHouseClient {

        private static final Logger log = LoggerFactory.getLogger(Agent.class);

        private static final long INITIAL_REPEAT_DELAY = 100L;

        private static final long MAX_REPEAT_DELAY = 1000L;

        private static final long REPEAT_DELAY_BACKOFF = 100L;

        private final AtomicReference<ClickHouseClient> client;

        Agent(ClickHouseClient client, ClickHouseConfig config) {
            this.client = new AtomicReference<>(client != null ? client : new DummyClient(config));
        }

        ClickHouseClient getClient() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean changeClient(ClickHouseClient currentClient, ClickHouseClient newClient) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ClickHouseResponse failover(ClickHouseRequest<?> sealedRequest, ClickHouseException exception, int times) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ClickHouseResponse repeat(ClickHouseRequest<?> sealedRequest, ClickHouseException exception, long timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ClickHouseResponse retry(ClickHouseRequest<?> sealedRequest, ClickHouseException exception, int times) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ClickHouseResponse handle(ClickHouseRequest<?> sealedRequest, Throwable cause) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ClickHouseResponse sendOnce(ClickHouseRequest<?> sealedRequest) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ClickHouseResponse send(ClickHouseRequest<?> sealedRequest) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean accept(ClickHouseProtocol protocol) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<? extends ClickHouseOption> getOptionClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void init(ClickHouseConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean ping(ClickHouseNode server, int timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public CompletableFuture<ClickHouseResponse> execute(ClickHouseRequest<?> request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseConfig getConfig() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final Logger log = LoggerFactory.getLogger(ClickHouseClientBuilder.class);

    static ServiceLoader<ClickHouseClient> loadClients() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean agent;

    protected ClickHouseConfig config;

    protected ClickHouseCredentials credentials;

    protected Object metricRegistry;

    protected ClickHouseNodeSelector nodeSelector;

    protected final Map<ClickHouseOption, Serializable> options;

    /**
     * Default constructor.
     */
    protected ClickHouseClientBuilder() {
        agent = true;
        config = null;
        metricRegistry = null;
        nodeSelector = null;
        options = new HashMap<>();
    }

    protected void resetConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseConfig getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseClient build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseClientBuilder agent(boolean agent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseClientBuilder config(ClickHouseConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseClientBuilder option(ClickHouseOption option, Serializable value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseClientBuilder removeOption(ClickHouseOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseClientBuilder clearOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseClientBuilder options(Map<ClickHouseOption, Serializable> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * public ClickHouseClientBuilder addUserType(Object... userTypeMappers) {
     * resetConfig(); return this; }
     */
    public ClickHouseClientBuilder defaultCredentials(ClickHouseCredentials credentials) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * public ClickHouseClientBuilder databaseChangeListener(@NonNull Object
     * listener) { resetConfig(); return this; }
     */
    public ClickHouseClientBuilder nodeSelector(ClickHouseNodeSelector nodeSelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseClientBuilder metricRegistry(Object metricRegistry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
