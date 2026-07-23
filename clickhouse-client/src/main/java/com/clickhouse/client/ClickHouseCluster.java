package com.clickhouse.client;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseUtils;

@Deprecated
public class ClickHouseCluster extends ClickHouseNodes {

    private static final long serialVersionUID = 8684489015067906319L;

    public static ClickHouseCluster of(ClickHouseNode node, ClickHouseNode... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseCluster of(String cluster, ClickHouseNode node, ClickHouseNode... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseCluster of(String cluster, Collection<ClickHouseNode> nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final String clusterName;

    /**
     * Constructs cluster object using policy and list of nodes. It could be slow
     * when {@link ClickHouseClientOption#AUTO_DISCOVERY} is enabled.
     *
     * @param cluster non-null cluster name
     * @param nodes   list of nodes
     */
    protected ClickHouseCluster(String cluster, Collection<ClickHouseNode> nodes) {
        super(nodes);
        this.clusterName = cluster;
    }

    public String getCluster() {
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
