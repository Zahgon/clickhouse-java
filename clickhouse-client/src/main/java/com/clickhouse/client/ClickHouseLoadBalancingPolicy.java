package com.clickhouse.client;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import com.clickhouse.client.ClickHouseNode.Status;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseDataStreamFactory;
import com.clickhouse.data.ClickHouseUtils;

/**
 * Load balancing policy. In general, a policy is responsible for 3 things: 1)
 * get node from a managed list; 2) managing node's status; and 3) optionally
 * schedule background tasks like node discovery and health check.
 */
@Deprecated
public abstract class ClickHouseLoadBalancingPolicy implements Serializable {

    static class DefaultPolicy extends ClickHouseLoadBalancingPolicy {

        @Override
        protected ScheduledExecutorService getScheduler() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class FirstAlivePolicy extends ClickHouseLoadBalancingPolicy {

        @Override
        protected ClickHouseNode get(ClickHouseNodes manager, ClickHouseNodeSelector t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void update(ClickHouseNodes manager, ClickHouseNode node, Status status) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class RandomPolicy extends ClickHouseLoadBalancingPolicy {

        private final Random rand;

        protected RandomPolicy() {
            // NOSONAR
            this.rand = new Random(System.currentTimeMillis());
        }

        @Override
        protected ClickHouseNode get(ClickHouseNodes manager, ClickHouseNodeSelector t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class RoundRobinPolicy extends ClickHouseLoadBalancingPolicy {

        @Override
        protected ClickHouseNode get(ClickHouseNodes manager, ClickHouseNodeSelector t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final long serialVersionUID = 1481796695764210324L;

    private static final Map<String, ClickHouseLoadBalancingPolicy> policies = new ConcurrentHashMap<>();

    static final ClickHouseLoadBalancingPolicy DEFAULT = new DefaultPolicy();

    static final String ERROR_NO_SUITABLE_NODE = "%s does not contain suitable node for %s";

    public static final String QUERY_GET_ALL_NODES = "select cluster, host_address, host_name, " + "replica_num, shard_num, shard_weight from system.clusters where is_local=1";

    public static final String QUERY_GET_CLUSTER_NODES = "select cluster, host_address, host_name, " + "replica_num, shard_num, shard_weight from system.clusters where is_local=1 and cluster=:cluster";

    public static final String QUERY_GET_OTHER_NODES = "select distinct cluster, :host, replica_num, shard_num, shard_weight " + "from system.clusters where is_local=0 and cluster in :cluster " + "order by estimated_recovery_time asc, shard_weight desc, shard_num asc, (errors_count + slowdowns_count) desc";

    /**
     * Similar as the default policy, which always picks the first healthy node.
     * Besides, it provides scheduler for node discovery and health check.
     */
    public static final String FIRST_ALIVE = "firstAlive";

    /**
     * Policy to pick a healthy node randomly from the list.
     */
    public static final String RANDOM = "random";

    /**
     * Policy to pick healthy node one after another based their order in the list.
     */
    public static final String ROUND_ROBIN = "roundRobin";

    static ClickHouseLoadBalancingPolicy create(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLoadBalancingPolicy of(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getQueryForAllLocalNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getQueryForClusterLocalNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getQueryForNonLocalNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final ClickHouseNode get(ClickHouseNodes manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseNode get(ClickHouseNodes manager, ClickHouseNodeSelector t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseNode suggest(ClickHouseNodes manager, ClickHouseNode server, Throwable failure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void update(ClickHouseNodes manager, ClickHouseNode node, Status status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ScheduledExecutorService getScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ScheduledFuture<?> schedule(ScheduledFuture<?> current, Runnable task, long interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
