package com.clickhouse.client;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import com.clickhouse.client.ClickHouseNode.Status;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.client.config.ClickHouseDefaults;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.ClickHouseValues;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;

/**
 * A generic node manager for managing one or more nodes which may or may not
 * belong to same cluster. It maintains two lists - one for healthy nodes and
 * the other for faulty ones. Behind the scene, there's background thread(s) for
 * discovering nodes and health check. Besides,
 * {@link ClickHouseLoadBalancingPolicy} is used to pickup available node and
 * moving node between lists according to its status.
 */
@Deprecated
public class ClickHouseNodes implements ClickHouseNodeManager {

    private static final Logger log = LoggerFactory.getLogger(ClickHouseNodes.class);

    private static final long serialVersionUID = 4931904980127690349L;

    private static final Map<String, ClickHouseNodes> cache = Collections.synchronizedMap(new WeakHashMap<>());

    private static final char[] separators = new char[] { '/', '?', '#' };

    static ClickHouseNodes create(String endpoints, Map<?, ?> defaultOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<ClickHouseNode> pickNodes(Collection<ClickHouseNode> source, ClickHouseNodeSelector selector, int groupSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void pickNodes(Collection<ClickHouseNode> source, ClickHouseNodeSelector selector, Set<ClickHouseNode> target, int groupSize, long currentTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String buildCacheKey(String uri, Map<?, ?> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseNodes of(String endpoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseNodes of(String endpoints, Map<?, ?> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseNodes of(String cacheKey, String endpoints, Map<?, ?> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Flag for exclusive health check.
     */
    protected final AtomicBoolean checking;

    /**
     * Index for retrieving next node.
     */
    protected final AtomicInteger index;

    /**
     * Lock for read and write {@code nodes} and {@code faultyNodes}.
     */
    protected final ReentrantReadWriteLock lock;

    /**
     * Maximum number of nodes can be used for operation at a time.
     */
    protected final int groupSize;

    /**
     * List of healthy nodes.
     */
    protected final LinkedList<ClickHouseNode> nodes;

    /**
     * List of faulty nodes.
     */
    protected final LinkedList<ClickHouseNode> faultyNodes;

    /**
     * Reference holding future of scheduled discovery.
     */
    protected final AtomicReference<ScheduledFuture<?>> discoveryFuture;

    /**
     * Reference holding future of scheduled health check.
     */
    protected final AtomicReference<ScheduledFuture<?>> healthCheckFuture;

    /**
     * Load balancing policy.
     */
    protected final ClickHouseLoadBalancingPolicy policy;

    /**
     * Load balancing tags for filtering out nodes.
     */
    protected final ClickHouseNodeSelector selector;

    /**
     * Flag indicating whether it's single node or not.
     */
    protected final boolean singleNode;

    /**
     * Template node.
     */
    protected final ClickHouseNode template;

    /**
     * Constructor for testing purpose.
     *
     * @param nodes non-empty list of nodes
     */
    ClickHouseNodes(Collection<ClickHouseNode> nodes) {
        this(nodes, nodes.iterator().next());
    }

    /**
     * Default constructor.
     *
     * @param nodes    non-empty list of nodes
     * @param template non-null template node
     */
    protected ClickHouseNodes(Collection<ClickHouseNode> nodes, ClickHouseNode template) {
        this.checking = new AtomicBoolean(false);
        this.index = new AtomicInteger(0);
        this.lock = new ReentrantReadWriteLock();
        // usually just healthy nodes
        this.nodes = new LinkedList<>();
        this.faultyNodes = new LinkedList<>();
        this.discoveryFuture = new AtomicReference<>(null);
        this.healthCheckFuture = new AtomicReference<>(null);
        this.template = template;
        this.groupSize = template.config.getIntOption(ClickHouseClientOption.NODE_GROUP_SIZE);
        Set<String> tags = new LinkedHashSet<>();
        ClickHouseNode.parseTags(template.config.getStrOption(ClickHouseClientOption.LOAD_BALANCING_TAGS), tags);
        this.policy = ClickHouseLoadBalancingPolicy.of(template.config.getStrOption(ClickHouseClientOption.LOAD_BALANCING_POLICY));
        this.selector = tags.isEmpty() ? ClickHouseNodeSelector.EMPTY : ClickHouseNodeSelector.of(null, tags);
        boolean autoDiscovery = false;
        for (ClickHouseNode n : nodes) {
            autoDiscovery = autoDiscovery || n.config.isAutoDiscovery();
            n.setManager(this);
        }
        if (autoDiscovery) {
            this.singleNode = false;
            this.discoveryFuture.getAndUpdate(current -> policy.schedule(current, ClickHouseNodes.this::discover, template.config.getIntOption(ClickHouseClientOption.NODE_DISCOVERY_INTERVAL)));
        } else {
            this.singleNode = nodes.size() == 1;
        }
        this.healthCheckFuture.getAndUpdate(current -> policy.schedule(current, ClickHouseNodes.this::check, template.config.getIntOption(ClickHouseClientOption.HEALTH_CHECK_INTERVAL)));
    }

    protected void queryClusterNodes(Collection<ClickHouseNode> seeds, Collection<ClickHouseNode> allNodes, Collection<ClickHouseNode> newHealthyNodes, Collection<ClickHouseNode> newFaultyNodes, Collection<ClickHouseNode> useless) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseNode get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSingleNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseNode apply(ClickHouseNodeSelector t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseNode suggestNode(ClickHouseNode server, Throwable failure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(ClickHouseNode node, Status status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void check() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void discover() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseNode getTemplate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<ClickHouseNode> getNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ClickHouseNode> getNodes(ClickHouseNodeSelector selector, int groupSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<ClickHouseNode> getFaultyNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ClickHouseNode> getFaultyNodes(ClickHouseNodeSelector selector, int groupSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLoadBalancingPolicy getPolicy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseNodeSelector getNodeSelector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ScheduledFuture<?>> scheduleDiscovery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ScheduledFuture<?>> scheduleHealthCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown() {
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
}
