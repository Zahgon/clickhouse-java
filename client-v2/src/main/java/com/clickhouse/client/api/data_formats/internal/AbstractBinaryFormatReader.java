package com.clickhouse.client.api.data_formats.internal;

import com.clickhouse.client.api.ClientConfigProperties;
import com.clickhouse.client.api.ClientException;
import com.clickhouse.client.api.DataTypeUtils;
import com.clickhouse.client.api.data_formats.ClickHouseBinaryFormatReader;
import com.clickhouse.client.api.internal.DataTypeConverter;
import com.clickhouse.client.api.internal.MapUtils;
import com.clickhouse.client.api.internal.ServerSettings;
import com.clickhouse.client.api.metadata.NoSuchColumnException;
import com.clickhouse.client.api.metadata.TableSchema;
import com.clickhouse.client.api.query.NullValueException;
import com.clickhouse.client.api.query.QuerySettings;
import com.clickhouse.client.api.serde.POJOFieldDeserializer;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.value.ClickHouseBitmap;
import com.clickhouse.data.value.ClickHouseGeoMultiPolygonValue;
import com.clickhouse.data.value.ClickHouseGeoPointValue;
import com.clickhouse.data.value.ClickHouseGeoPolygonValue;
import com.clickhouse.data.value.ClickHouseGeoRingValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.temporal.TemporalAmount;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class AbstractBinaryFormatReader implements ClickHouseBinaryFormatReader {

    public static final Map<ClickHouseDataType, Class<?>> NO_TYPE_HINT_MAPPING = Collections.emptyMap();

    private static final Logger LOG = LoggerFactory.getLogger(AbstractBinaryFormatReader.class);

    protected InputStream input;

    protected BinaryStreamReader binaryStreamReader;

    protected DataTypeConverter dataTypeConverter;

    private TableSchema schema;

    private ClickHouseColumn[] columns;

    private Map[] convertions;

    private boolean hasNext = true;

    // reader is in initial state, no records have been read yet
    private boolean initialState = true;

    protected AbstractBinaryFormatReader(InputStream inputStream, QuerySettings querySettings, TableSchema schema, BinaryStreamReader.ByteBufferAllocator byteBufferAllocator, Map<ClickHouseDataType, Class<?>> defaultTypeHintMap) {
        this.input = inputStream;
        Map<String, Object> settings = querySettings == null ? Collections.emptyMap() : querySettings.getAllSettings();
        Boolean useServerTimeZone = (Boolean) settings.get(ClientConfigProperties.USE_SERVER_TIMEZONE.getKey());
        TimeZone timeZone = (useServerTimeZone == Boolean.TRUE && querySettings != null) ? querySettings.getServerTimeZone() : (TimeZone) settings.get(ClientConfigProperties.USE_TIMEZONE.getKey());
        if (timeZone == null) {
            throw new ClientException("Time zone is not set. (useServerTimezone:" + useServerTimeZone + ")");
        }
        boolean jsonAsString = MapUtils.getFlag(settings, ClientConfigProperties.serverSetting(ServerSettings.OUTPUT_FORMAT_BINARY_WRITE_JSON_AS_STRING), false);
        this.binaryStreamReader = new BinaryStreamReader(inputStream, timeZone, LOG, byteBufferAllocator, jsonAsString, defaultTypeHintMap);
        if (schema != null) {
            setSchema(schema);
        }
        // singleton while no need to customize conversion
        this.dataTypeConverter = DataTypeConverter.INSTANCE;
    }

    protected Object[] currentRecord;

    protected Object[] nextRecord;

    protected boolean nextRecordEmpty = true;

    public boolean readToPOJO(Map<String, POJOFieldDeserializer> deserializers, Object obj) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean readRecord(Map<String, Object> record) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean readRecord(Object[] record) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T readValue(int colIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T readValue(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void readNextRecord() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void endReached() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setSchema(TableSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map[] getConvertions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TableSchema getSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getString(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getString(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private <T> T readNumberValue(int index, NumberConverter.NumberType targetType) {
        int colIndex = index - 1;
        Function<Object, Object> converter = (Function<Object, Object>) convertions[colIndex].get(targetType);
        if (converter != null) {
            Object value = readValue(index);
            if (value == null) {
                if (targetType == NumberConverter.NumberType.BigInteger || targetType == NumberConverter.NumberType.BigDecimal) {
                    return null;
                }
                throw new NullValueException("Column at index " + index + " has null value and it cannot be cast to " + targetType.getTypeName());
            }
            return (T) converter.apply(value);
        } else {
            throw new ClientException("Column at index " + index + " " + columns[colIndex].getDataType().name() + " cannot be converted to " + targetType.getTypeName());
        }
    }

    @Override
    public byte getByte(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getShort(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getInteger(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLong(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getFloat(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getDouble(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getBoolean(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger getBigInteger(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigDecimal getBigDecimal(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getInstant(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ZonedDateTime getZonedDateTime(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Duration getDuration(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TemporalAmount getTemporalAmount(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Inet4Address getInet4Address(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Inet6Address getInet6Address(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UUID getUUID(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoPointValue getGeoPoint(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoRingValue getGeoRing(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoPolygonValue getGeoPolygon(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoMultiPolygonValue getGeoMultiPolygon(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> List<T> getList(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private <T> T getPrimitiveArray(int index, Class<?> componentType) {
        try {
            Object value = readValue(index);
            if (value == null) {
                return null;
            }
            if (value instanceof BinaryStreamReader.ArrayValue) {
                BinaryStreamReader.ArrayValue array = (BinaryStreamReader.ArrayValue) value;
                if (array.itemType.isPrimitive()) {
                    return (T) array.array;
                } else {
                    throw new ClientException("Array is not of primitive type");
                }
            } else if (value instanceof List<?>) {
                List<?> list = (List<?>) value;
                Object array = Array.newInstance(componentType, list.size());
                for (int i = 0; i < list.size(); i++) {
                    Array.set(array, i, list.get(i));
                }
                return (T) array;
            } else if (componentType == byte.class) {
                if (value instanceof String) {
                    return (T) ((String) value).getBytes(StandardCharsets.UTF_8);
                } else if (value instanceof InetAddress) {
                    return (T) ((InetAddress) value).getAddress();
                }
            }
            throw new ClientException("Column is not of array type");
        } catch (ClassCastException e) {
            throw new ClientException("Column is not of array type", e);
        }
    }

    @Override
    public byte[] getByteArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int[] getIntArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long[] getLongArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float[] getFloatArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double[] getDoubleArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean[] getBooleanArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short[] getShortArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getStringArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] getObjectArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasValue(int colIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasValue(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte getByte(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getShort(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getInteger(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLong(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getFloat(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getDouble(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getBoolean(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger getBigInteger(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigDecimal getBigDecimal(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getInstant(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Instant objectToInstant(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ZonedDateTime getZonedDateTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Duration getDuration(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TemporalAmount getTemporalAmount(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Inet4Address getInet4Address(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Inet6Address getInet6Address(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UUID getUUID(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoPointValue getGeoPoint(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoRingValue getGeoRing(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoPolygonValue getGeoPolygon(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoMultiPolygonValue getGeoMultiPolygon(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> List<T> getList(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] getByteArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int[] getIntArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long[] getLongArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float[] getFloatArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double[] getDoubleArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean[] getBooleanArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short[] getShortArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getStringArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] getObjectArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] getTuple(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] getTuple(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte getEnum8(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte getEnum8(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getEnum16(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getEnum16(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDate getLocalDate(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDate getLocalDate(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static LocalDate objectToLocalDate(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalTime getLocalTime(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalTime getLocalTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static LocalTime objectToLocalTime(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDateTime getLocalDateTime(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDateTime getLocalDateTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static LocalDateTime objectToLocalDateTime(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OffsetDateTime getOffsetDateTime(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OffsetDateTime getOffsetDateTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmap getClickHouseBitmap(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmap getClickHouseBitmap(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class RecordWrapper implements Map<String, Object> {

        private final WeakReference<Object[]> recordRef;

        private final WeakReference<TableSchema> schemaRef;

        int size;

        public RecordWrapper(Object[] record, TableSchema schema) {
            this.recordRef = new WeakReference<>(record);
            this.schemaRef = new WeakReference<>(schema);
            this.size = record.length;
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("ConstantConditions")
        public boolean containsKey(Object key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean containsValue(Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("ConstantConditions")
        public Object get(Object key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object put(String key, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object remove(Object key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void putAll(Map<? extends String, ?> m) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("ConstantConditions")
        public Set<String> keySet() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("ConstantConditions")
        public Collection<Object> values() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("ConstantConditions")
        public Set<Entry<String, Object>> entrySet() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
