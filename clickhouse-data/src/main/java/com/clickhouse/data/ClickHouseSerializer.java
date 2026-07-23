package com.clickhouse.data;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * Functional interface for serializtion.
 */
@Deprecated
@FunctionalInterface
public interface ClickHouseSerializer {

    static class CompositeSerializer implements ClickHouseSerializer {

        protected final ClickHouseSerializer[] serializers;

        protected CompositeSerializer(ClickHouseSerializer[] serializers) {
            this.serializers = serializers;
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Default serializer simply does nothing.
     */
    static ClickHouseSerializer DO_NOTHING = (v, o) -> {
    };

    /**
     * Default deserializer throws IOException to inform caller serialization is
     * not supported.
     */
    static ClickHouseSerializer NOT_SUPPORTED = (v, o) -> {
        throw new IOException("Serialization is not supported");
    };

    static String TYPE_NAME = "Serializer";

    static ClickHouseSerializer of(ClickHouseSerializer first, ClickHouseSerializer... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseSerializer of(List<ClickHouseSerializer> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes serialized value to output stream.
     *
     * @param value  non-null value to be serialized
     * @param output non-null output stream
     * @throws IOException when failed to write data to output stream
     */
    void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException;
}
