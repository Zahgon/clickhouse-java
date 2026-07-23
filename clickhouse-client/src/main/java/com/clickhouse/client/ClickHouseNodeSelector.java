package com.clickhouse.client;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;

/**
 * This class maintains two immutable collections: preferred protocols and tags.
 * Usually it will be used in two scenarios: 1) find suitable
 * {@link ClickHouseClient} according to preferred protocol(s); and 2) pick
 * suitable {@link ClickHouseNode} to connect to.
 */
@Deprecated
public class ClickHouseNodeSelector implements Serializable {

    private static final Logger log = LoggerFactory.getLogger(ClickHouseNodeSelector.class);

    private static final long serialVersionUID = 488571984297086418L;

    /**
     * Empty node selector matches all clients and nodes.
     */
    public static final ClickHouseNodeSelector EMPTY = new ClickHouseNodeSelector(Collections.emptyList(), Collections.emptyList());

    public static ClickHouseNodeSelector of(ClickHouseProtocol protocol, ClickHouseProtocol... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseNodeSelector of(String tag, String... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseNodeSelector of(Collection<ClickHouseProtocol> protocols, Collection<String> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final List<ClickHouseProtocol> protocols;

    private final Set<String> tags;

    /**
     * Default constructor.
     *
     * @param protocols preferred protocols
     * @param tags      preferred tags
     */
    protected ClickHouseNodeSelector(Collection<ClickHouseProtocol> protocols, Collection<String> tags) {
        if (protocols == null || protocols.isEmpty()) {
            this.protocols = Collections.emptyList();
        } else {
            List<ClickHouseProtocol> p = new ArrayList<>(protocols.size());
            for (ClickHouseProtocol protocol : protocols) {
                if (protocol == ClickHouseProtocol.ANY) {
                    p.clear();
                    break;
                } else if (protocol != null && !p.contains(protocol)) {
                    p.add(protocol);
                }
            }
            this.protocols = p.isEmpty() ? Collections.emptyList() : Collections.unmodifiableList(p);
        }
        if (tags == null || tags.isEmpty()) {
            this.tags = Collections.emptySet();
        } else {
            Set<String> t = new HashSet<>();
            for (String tag : tags) {
                if (tag != null && !(tag = tag.trim()).isEmpty()) {
                    t.add(tag);
                }
            }
            this.tags = t.isEmpty() ? Collections.emptySet() : Collections.unmodifiableSet(t);
        }
    }

    public List<ClickHouseProtocol> getPreferredProtocols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getPreferredTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean match(ClickHouseClient client) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean match(ClickHouseNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean matchAnyOfPreferredProtocols(ClickHouseProtocol protocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean matchAllPreferredTags(Collection<String> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean matchAnyOfPreferredTags(Collection<String> tags) {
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
