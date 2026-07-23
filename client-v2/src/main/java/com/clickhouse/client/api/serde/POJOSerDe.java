package com.clickhouse.client.api.serde;

import com.clickhouse.client.api.data_formats.RowBinaryFormatSerializer;
import com.clickhouse.client.api.data_formats.internal.SerializerUtils;
import com.clickhouse.client.api.metadata.ColumnToMethodMatchingStrategy;
import com.clickhouse.client.api.metadata.TableSchema;
import com.clickhouse.data.ClickHouseColumn;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * This class glues serialization staff together
 */
public class POJOSerDe {

    private static final Logger LOG = LoggerFactory.getLogger(POJOSerDe.class);

    private final ColumnToMethodMatchingStrategy columnToMethodMatchingStrategy;

    // POJO serializer mapping (class -> (schemaKey -> (column -> serializer)))
    private final Map<Class<?>, Map<String, Map<String, POJOFieldSerializer>>> serializers;

    // POJO deserializer mapping (class -> (schemaKey -> (column -> deserializer)))
    private final Map<Class<?>, Map<String, Map<String, POJOFieldDeserializer>>> deserializers;

    public POJOSerDe(ColumnToMethodMatchingStrategy matchingStrategy) {
        this.columnToMethodMatchingStrategy = matchingStrategy;
        this.serializers = new ConcurrentHashMap<>();
        this.deserializers = new ConcurrentHashMap<>();
    }

    public void registerClass(Class<?> clazz, TableSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, POJOFieldSerializer> getFieldSerializers(Class<?> clazz, TableSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, POJOFieldDeserializer> getFieldDeserializers(Class<?> clazz, TableSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
