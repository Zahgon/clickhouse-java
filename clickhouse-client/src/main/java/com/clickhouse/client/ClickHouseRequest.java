package com.clickhouse.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.Optional;
import java.util.Properties;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.client.config.ClickHouseDefaults;
import com.clickhouse.config.ClickHouseConfigChangeListener;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseCompression;
import com.clickhouse.data.ClickHouseDeferredValue;
import com.clickhouse.data.ClickHouseExternalTable;
import com.clickhouse.data.ClickHouseFile;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseFreezableMap;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHousePassThruStream;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;
import com.clickhouse.data.ClickHouseWriter;

/**
 * Request object holding references to {@link ClickHouseClient},
 * {@link ClickHouseNode}, format, sql, options and settings etc. for execution.
 */
@Deprecated
@SuppressWarnings("squid:S119")
public class ClickHouseRequest<SelfT extends ClickHouseRequest<SelfT>> implements Serializable {

    private static final Set<String> SPECIAL_SETTINGS;

    static final String PARAM_SETTING = "setting";

    static {
        Set<String> set = new HashSet<>();
        set.add(ClickHouseClientOption.QUERY_ID.getKey());
        set.add(ClickHouseClientOption.SESSION_ID.getKey());
        set.add(ClickHouseClientOption.SESSION_CHECK.getKey());
        set.add(ClickHouseClientOption.SESSION_TIMEOUT.getKey());
        SPECIAL_SETTINGS = Collections.unmodifiableSet(set);
    }

    static class PipedWriter implements ClickHouseWriter {

        private final ClickHouseDeferredValue<ClickHouseInputStream> input;

        PipedWriter(ClickHouseDeferredValue<ClickHouseInputStream> input) {
            this.input = input;
        }

        @Override
        public void write(ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Mutation request.
     */
    public static class Mutation extends ClickHouseRequest<Mutation> {

        protected Mutation(ClickHouseRequest<?> request, boolean sealed) {
            super(request.getClient(), request.server, request.serverRef, request.options, sealed);
            if (request.options.isFreezed()) {
                this.options.freeze();
            }
            // use headless format if possible
            if (!sealed) {
                format(request.getFormat().defaultInputFormat());
            }
            this.settings.putAll(request.settings);
            if (request.settings.isFreezed()) {
                this.settings.freeze();
            }
            this.txRef.set(request.txRef.get());
            this.changeListener = request.changeListener;
            this.serverListener = request.serverListener;
        }

        @Override
        protected String getQuery() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Mutation format(ClickHouseFormat format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Mutation data(ClickHouseWriter writer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Mutation data(ClickHousePassThruStream stream) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Mutation data(String file) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Mutation data(String file, ClickHouseCompression compression) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Mutation data(String file, ClickHouseCompression compression, int compressionLevel) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Mutation data(InputStream input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Mutation data(ClickHouseInputStream input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Mutation data(ClickHouseDeferredValue<ClickHouseInputStream> input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Mutation table(String table, String queryId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Mutation seal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final long serialVersionUID = 4990313525960702287L;

    static final String PROP_DATA = "data";

    static final String PROP_MANAGER = "manager";

    static final String PROP_OUTPUT = "output";

    static final String PROP_PREPARED_QUERY = "preparedQuery";

    static final String PROP_QUERY = "query";

    static final String PROP_QUERY_ID = "queryId";

    static final String PROP_TRANSACTION = "transaction";

    static final String PROP_WRITER = "writer";

    private final boolean sealed;

    private final ClickHouseClient client;

    protected final AtomicReference<ClickHouseRequestManager> managerRef;

    protected final Function<ClickHouseNodeSelector, ClickHouseNode> server;

    protected final AtomicReference<ClickHouseNode> serverRef;

    protected final AtomicReference<ClickHouseTransaction> txRef;

    protected final List<ClickHouseExternalTable> externalTables;

    protected final ClickHouseFreezableMap<ClickHouseOption, Serializable> options;

    protected final ClickHouseFreezableMap<String, Serializable> settings;

    protected final Map<String, String> namedParameters;

    protected transient ClickHouseWriter writer;

    protected transient ClickHouseDeferredValue<ClickHouseInputStream> input;

    protected transient ClickHouseDeferredValue<ClickHouseOutputStream> output;

    protected String queryId;

    protected String sql;

    protected ClickHouseParameterizedQuery preparedQuery;

    protected transient ClickHouseConfigChangeListener<ClickHouseRequest<?>> changeListener;

    protected transient BiConsumer<ClickHouseNode, ClickHouseNode> serverListener;

    // cache
    protected transient ClickHouseConfig config;

    protected transient List<String> statements;

    @SuppressWarnings("squid:S1905")
    protected ClickHouseRequest(ClickHouseClient client, Function<ClickHouseNodeSelector, ClickHouseNode> server, AtomicReference<ClickHouseNode> ref, Map<ClickHouseOption, Serializable> options, boolean sealed) {
        if (client == null || server == null) {
            throw new IllegalArgumentException("Non-null client and server are required");
        }
        this.client = client;
        this.managerRef = new AtomicReference<>(null);
        this.server = (Function<ClickHouseNodeSelector, ClickHouseNode> & Serializable) server;
        this.serverRef = ref == null ? new AtomicReference<>(null) : ref;
        this.txRef = new AtomicReference<>(null);
        this.externalTables = new LinkedList<>();
        // TODO configurable whitelist? maybe later
        this.options = ClickHouseFreezableMap.of(new HashMap<>(), ClickHouseClientOption.SESSION_ID);
        this.settings = ClickHouseFreezableMap.of(new LinkedHashMap<>(client.getConfig().getCustomSettings()), ClickHouseTransaction.SETTING_IMPLICIT_TRANSACTION);
        options(options);
        this.namedParameters = new HashMap<>();
        this.sealed = sealed;
    }

    protected <T> T changeProperty(String property, T oldValue, T newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseNode changeServer(ClickHouseNode currentServer, ClickHouseNode newServer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkSealed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseClient getClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void resetCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseRequest<SelfT> copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseRequestManager getManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSealed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTransactional() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasInputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasOutputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ClickHouseNode getServer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseConfig getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseTransaction getTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ClickHouseConfigChangeListener<ClickHouseRequest<?>> getChangeListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final BiConsumer<ClickHouseNode, ClickHouseNode> getServerListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ClickHouseInputStream> getInputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ClickHouseWriter> getWriter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ClickHouseOutputStream> getOutputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ClickHouseExternalTable> getExternalTables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseFormat getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getQueryId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseParameterizedQuery getPreparedQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT freezeSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT unfreezeSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Serializable> T getSetting(String setting, Class<T> valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Serializable> T getSetting(String setting, T defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSetting(String setting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Serializable> getSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getSessionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getStatements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getStatements(boolean withSettings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT compressServerResponse(boolean enable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT compressServerResponse(ClickHouseCompression compressAlgorithm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT compressServerResponse(boolean enable, ClickHouseCompression compressAlgorithm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT compressServerResponse(boolean enable, ClickHouseCompression compressAlgorithm, int compressLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT decompressClientRequest(boolean enable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT decompressClientRequest(ClickHouseCompression compressAlgorithm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT decompressClientRequest(boolean enable, ClickHouseCompression compressAlgorithm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT decompressClientRequest(boolean enable, ClickHouseCompression compressAlgorithm, int compressLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT addExternal(ClickHouseExternalTable table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT external(ClickHouseExternalTable table, ClickHouseExternalTable... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT external(Collection<ClickHouseExternalTable> tables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT format(ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT manager(ClickHouseRequestManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT freezeOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT unfreezeOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT option(ClickHouseOption option, Serializable value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT options(Map<ClickHouseOption, Serializable> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT options(Properties options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasOption(ClickHouseOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasOption(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT output(ClickHousePassThruStream stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT output(String file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT output(String file, ClickHouseCompression compression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT output(String file, ClickHouseCompression compression, int compressionLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT output(OutputStream output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT output(ClickHouseOutputStream output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT output(ClickHouseDeferredValue<ClickHouseOutputStream> output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT params(Collection<String> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT params(ClickHouseValue value, ClickHouseValue... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT params(ClickHouseValue[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT params(String value, String... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT params(String[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT params(Object value, Object... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT params(Object[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT params(Map<String, String> namedParams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT query(ClickHouseParameterizedQuery query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT query(String sql) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT query(ClickHouseParameterizedQuery query, String queryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT query(String query, String queryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT settings(Map<String, Serializable> settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT clearSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT clearSession() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT session(String sessionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT session(String sessionId, Boolean check) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT session(String sessionId, Integer timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT session(String sessionId, Boolean check, Integer timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT set(String setting, Serializable value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT set(String setting, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public final SelfT setChangeListener(ClickHouseConfigChangeListener<ClickHouseRequest<?>> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public final SelfT setServerListener(BiConsumer<ClickHouseNode, ClickHouseNode> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT table(String table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT table(String table, String queryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SelfT transaction() throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT transaction(int timeout) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT transaction(ClickHouseTransaction transaction) throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT use(String database) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT removeExternal(ClickHouseExternalTable external) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT removeExternal(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT removeOption(ClickHouseOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT removeSetting(String setting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public SelfT reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseRequest<SelfT> seal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mutation write() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<ClickHouseResponse> execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseResponse executeAndWait() throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseResponse executeWithinTransaction() throws ClickHouseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Executes the request within an implicit transaction. When
     * {@code useImplicitTransaction} is set to {@code true}, it enforces the client
     * to use {@code implicit_transaction} setting which is only available in
     * ClickHouse 22.7+. Otherwise, new transaction will be always created and
     * started right before the query, and it will be committed or rolled back
     * afterwards automatically.
     *
     * @param useImplicitTransaction {@code true} to use native implicit transaction
     *                               requiring ClickHouse 22.7+ with minimum
     *                               overhead(no session on server side and no
     *                               additional objects on client side); false to
     *                               use auto-commit transaction
     * @return non-null response
     * @throws ClickHouseException when error occurred during execution
     * @deprecated will be removed in the future, once the minimum supported version
     *             of ClickHouse is 22.7 or above
     */
    @Deprecated
    public ClickHouseResponse executeWithinTransaction(boolean useImplicitTransaction) throws ClickHouseException {
        if (useImplicitTransaction) {
            return set(ClickHouseTransaction.SETTING_IMPLICIT_TRANSACTION, 1).transaction(null).executeAndWait();
        }
        ClickHouseTransaction tx = null;
        try {
            tx = getManager().createImplicitTransaction(this);
            // transaction will be committed only when the response is fully consumed
            return getClient().executeAndWait(transaction(tx));
        } catch (Exception e) {
            if (tx != null) {
                try {
                    tx.rollback();
                } catch (Exception ex) {
                    // ignore
                }
            }
            throw ClickHouseException.of(e, getServer());
        } finally {
            transaction(null);
        }
    }
}
