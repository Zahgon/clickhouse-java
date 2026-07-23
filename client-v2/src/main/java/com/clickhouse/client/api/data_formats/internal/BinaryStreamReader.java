package com.clickhouse.client.api.data_formats.internal;

import com.clickhouse.client.api.ClientException;
import com.clickhouse.client.api.DataTypeUtils;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.ClickHouseEnum;
import com.clickhouse.data.value.ClickHouseBitmap;
import org.slf4j.Logger;
import org.slf4j.helpers.NOPLogger;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZonedDateTime;
import java.time.temporal.TemporalAmount;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;

/**
 * This class is not thread safe and should not be shared between multiple threads.
 * Internally it may use a shared buffer to read data from the input stream.
 * It is done mainly to reduce extra memory allocations for reading numbers.
 */
public class BinaryStreamReader {

    public static final Class<?> NO_TYPE_HINT = null;

    private final InputStream input;

    private final Logger log;

    private final TimeZone timeZone;

    private final ByteBufferAllocator bufferAllocator;

    private final boolean jsonAsString;

    private final Class<?> arrayDefaultTypeHint;

    private static final int SB_INIT_SIZE = 100;

    private ClickHouseColumn lastDataColumn = null;

    /**
     * Createa a BinaryStreamReader instance that will use the provided buffer allocator.
     *
     * @param input - source of raw data in a suitable format
     * @param timeZone - timezone to use for date and datetime values
     * @param log - logger
     * @param bufferAllocator - byte buffer allocator
     * @param jsonAsString - use string to serialize/deserialize JSON columns
     * @param typeHintMapping - what type use as hint if hint is not set or may not be known.
     */
    BinaryStreamReader(InputStream input, TimeZone timeZone, Logger log, ByteBufferAllocator bufferAllocator, boolean jsonAsString, Map<ClickHouseDataType, Class<?>> typeHintMapping) {
        this.log = log == null ? NOPLogger.NOP_LOGGER : log;
        this.timeZone = timeZone;
        this.input = input;
        this.bufferAllocator = bufferAllocator;
        this.jsonAsString = jsonAsString;
        this.arrayDefaultTypeHint = typeHintMapping == null || typeHintMapping.isEmpty() ? NO_TYPE_HINT : typeHintMapping.get(ClickHouseDataType.Array);
    }

    public <T> T readValue(ClickHouseColumn column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T> T readValue(ClickHouseColumn column, Class<?> typeHint) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TemporalAmount readIntervalValue(ClickHouseDataType dataType, InputStream input) throws IOException {
        BigInteger v = readBigIntegerLE(8, true);
        switch(dataType) {
            case IntervalYear:
                return Period.ofYears(v.intValue());
            case IntervalQuarter:
                return Period.ofMonths(3 * v.intValue());
            case IntervalMonth:
                return Period.ofMonths(v.intValue());
            case IntervalWeek:
                return Period.ofWeeks(v.intValue());
            case IntervalDay:
                return Period.ofDays(v.intValue());
            case IntervalHour:
                return Duration.ofHours(v.longValue());
            case IntervalMinute:
                return Duration.ofMinutes(v.longValue());
            case IntervalSecond:
                return Duration.ofSeconds(v.longValue());
            case IntervalMicrosecond:
                return Duration.ofNanos(v.longValue() * 1000);
            case IntervalMillisecond:
                return Duration.ofMillis(v.longValue());
            case IntervalNanosecond:
                return Duration.ofNanos(v.longValue());
            default:
                throw new ClientException("Unsupported interval type: " + dataType);
        }
    }

    private static <T> T convertDateTime(ZonedDateTime value, Class<?> typeHint) {
        if (typeHint == null) {
            return (T) value;
        }
        if (LocalDateTime.class.isAssignableFrom(typeHint)) {
            return (T) value.toLocalDateTime();
        } else if (LocalDate.class.isAssignableFrom(typeHint)) {
            return (T) value.toLocalDate();
        }
        return (T) value;
    }

    private static <T> T convertArray(ArrayValue value, Class<?> typeHint) {
        if (typeHint == null) {
            return (T) value;
        }
        if (typeHint == Object.class) {
            return (T) value.asList();
        }
        if (List.class.isAssignableFrom(typeHint)) {
            return (T) value.asList();
        }
        if (typeHint.isArray()) {
            return (T) value.array;
        }
        return (T) value;
    }

    private byte[] int16Buff = new byte[INT16_SIZE];

    public short readShortLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static short readShortLE(InputStream input, byte[] buff) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private byte[] int32Buff = new byte[INT32_SIZE];

    public int readIntLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readIntLE(InputStream input, byte[] buff) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private byte[] int64Buff = new byte[INT64_SIZE];

    public long readLongLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long readLongLE(InputStream input, byte[] buff) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte readByte() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public short readUnsignedByte() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int readUnsignedShortLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readUnsignedShortLE(InputStream input, byte[] buff) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long readUnsignedIntLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long readUnsignedIntLE(InputStream input, byte[] buff) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigInteger readBigIntegerLE(int len, boolean unsigned) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final int INT16_SIZE = 2;

    public static final int INT32_SIZE = 4;

    public static final int INT64_SIZE = 8;

    public static final int INT128_SIZE = 16;

    public static final int INT256_SIZE = 32;

    public static BigInteger readBigIntegerLE(InputStream input, byte[] buff, int len, boolean unsigned) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float readFloatLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final byte[] B1 = new byte[8];

    public double readDoubleLE() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigDecimal readDecimal(int precision, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] readNBytes(InputStream inputStream, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] readNBytes(InputStream inputStream, byte[] buffer, int offset, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private byte[] readNBytesLE(InputStream input, int len) throws IOException {
        return readNBytesLE(input, bufferAllocator.allocate(len), 0, len);
    }

    public static byte[] readNBytesLE(InputStream input, byte[] buffer, int offset, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArrayValue readArray(ClickHouseColumn column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArrayValue readArrayItem(ClickHouseColumn itemTypeColumn, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void skipValue(ClickHouseColumn column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ArrayValue {

        final int length;

        final Class<?> itemType;

        final Object array;

        int nextPos = 0;

        public ArrayValue(Class<?> itemType, int length) {
            this.itemType = itemType;
            this.length = length;
            try {
                if (itemType.isArray()) {
                    array = Array.newInstance(Object[].class, length);
                } else {
                    array = Array.newInstance(itemType, length);
                }
            } catch (Exception e) {
                throw new IllegalArgumentException("Failed to create array of type: " + itemType, e);
            }
        }

        public int length() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object get(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void set(int index, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean append(Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private List<?> list = null;

        public synchronized <T> List<T> asList() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object getArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object[] getArrayOfObjects() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object[] toObjectArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class EnumValue extends Number {

        public final String name;

        public final int value;

        public EnumValue(String name, int value) {
            this.name = name;
            this.value = value;
        }

        @Override
        public int intValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long longValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public float floatValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public double doubleValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public Map<?, ?> readMap(ClickHouseColumn column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] readTuple(ClickHouseColumn column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArrayValue readNested(ClickHouseColumn column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object readVariant(ClickHouseColumn column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[] readGeoPoint() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[][] readGeoRing() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[][][] readGeoPolygon() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a GEO multipolygon as an array of polygons.
     * @return multipolygon
     * @throws IOException when IO error occurs
     */
    private double[][][][] readGeoMultiPolygon() throws IOException {
        int count = readVarInt(input);
        double[][][][] value = new double[count][][][];
        for (int i = 0; i < count; i++) {
            value[i] = readGeoPolygon();
        }
        return value;
    }

    public static int readVarInt(InputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a Date value from internal input stream.
     * @param tz - timezone
     * @return ZonedDateTime
     * @throws IOException when IO error occurs
     */
    private ZonedDateTime readDate(TimeZone tz) throws IOException {
        return readDate(input, bufferAllocator.allocate(INT16_SIZE), tz);
    }

    public static ZonedDateTime readDate(InputStream input, byte[] buff, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZonedDateTime readDate32(TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalDate readDateAsLocalDate() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalDate readDate32AsLocalDate() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalDateTime readTime() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalDateTime readTime64(int precision) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZonedDateTime readDate32(InputStream input, byte[] buff, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ZonedDateTime readDateTime32(TimeZone tz) throws IOException {
        return readDateTime32(input, bufferAllocator.allocate(INT32_SIZE), tz);
    }

    public static ZonedDateTime readDateTime32(InputStream input, byte[] buff, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZonedDateTime readDateTime64(int scale, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Bases for datetime64.
     */
    public static final int[] BASES = new int[] { 1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000 };

    public static ZonedDateTime readDateTime64(InputStream input, byte[] buff, int scale, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final byte[] STRING_BUFF = new byte[1024];

    public String readString() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String readString(InputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readByteOrEOF(InputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public interface ByteBufferAllocator {

        byte[] allocate(int size);
    }

    /**
     * Byte allocator that creates a new byte array for each request.
     */
    public static class DefaultByteBufferAllocator implements ByteBufferAllocator {

        @Override
        public byte[] allocate(int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static boolean isReadToPrimitive(ClickHouseDataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ClickHouseBitmap readBitmap(ClickHouseColumn column) throws IOException {
        return ClickHouseBitmap.deserialize(input, column.getNestedColumns().get(0).getDataType());
    }

    /**
     * Byte allocator that caches preallocated byte arrays for small sizes.
     */
    public static class CachingByteBufferAllocator implements ByteBufferAllocator {

        private static final int MAX_PREALLOCATED_SIZE = 32;

        private final byte[][] preallocated = new byte[MAX_PREALLOCATED_SIZE + 1][];

        public CachingByteBufferAllocator() {
            for (int i = 0; i < preallocated.length; i++) {
                preallocated[i] = new byte[i];
            }
        }

        @Override
        public byte[] allocate(int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private ClickHouseColumn readDynamicData() throws IOException {
        byte tag = readByte();
        ClickHouseDataType type = ClickHouseDataType.binTag2Type.get(tag);
        if (type == null) {
            if (tag == ClickHouseDataType.DateTime64.getBinTag() - 1) {
                // without timezone
                byte scale = readByte();
                return ClickHouseColumn.of("v", "DateTime64(" + scale + ")");
            } else if (tag == ClickHouseDataType.CUSTOM_TYPE_BIN_TAG) {
                String typeName = readString(input);
                return ClickHouseColumn.of("v", typeName);
            } else if (tag == ClickHouseDataType.TUPLE_WITH_NAMES_BIN_TAG || tag == ClickHouseDataType.TUPLE_WITHOUT_NAMES_BIN_TAG) {
                int size = readVarInt(input);
                StringBuilder typeNameBuilder = new StringBuilder(SB_INIT_SIZE);
                typeNameBuilder.append("Tuple(");
                final boolean readName = tag == ClickHouseDataType.TUPLE_WITH_NAMES_BIN_TAG;
                for (int i = 0; i < size; i++) {
                    if (readName) {
                        String name = readString(input);
                        typeNameBuilder.append(name).append(' ');
                    }
                    ClickHouseColumn column = readDynamicData();
                    typeNameBuilder.append(column.getOriginalTypeName()).append(',');
                }
                typeNameBuilder.setLength(typeNameBuilder.length() - 1);
                typeNameBuilder.append(")");
                return ClickHouseColumn.of("v", typeNameBuilder.toString());
            } else {
                throw new ClientException("Unsupported data type with tag " + tag);
            }
        }
        switch(type) {
            case Array:
                {
                    ClickHouseColumn elementColumn = readDynamicData();
                    return ClickHouseColumn.of("v", "Array(" + elementColumn.getOriginalTypeName() + ")");
                }
            case DateTime32:
                {
                    String timezone = readString(input);
                    return ClickHouseColumn.of("v", "DateTime32(" + timezone + ")");
                }
            case DateTime64:
                {
                    byte scale = readByte();
                    String timezone = readString(input);
                    return ClickHouseColumn.of("v", "DateTime64(" + scale + (timezone.isEmpty() ? "" : ", " + timezone) + ")");
                }
            case Decimal:
            case Decimal32:
            case Decimal64:
            case Decimal128:
            case Decimal256:
                {
                    int precision = readByte();
                    int scale = readByte();
                    return ClickHouseColumn.of("v", ClickHouseDataType.binTag2Type.get(tag), false, precision, scale);
                }
            case Dynamic:
                {
                    int maxTypes = readVarInt(input);
                    return ClickHouseColumn.of("v", "Dynamic(" + maxTypes + ")");
                }
            case Enum:
            case Enum8:
            case Enum16:
                {
                    int constants = readVarInt(input);
                    int[] values = new int[constants];
                    String[] names = new String[constants];
                    ClickHouseDataType enumType = constants > 127 ? ClickHouseDataType.Enum16 : ClickHouseDataType.Enum8;
                    for (int i = 0; i < constants; i++) {
                        names[i] = readString(input);
                        if (enumType == ClickHouseDataType.Enum8) {
                            values[i] = readUnsignedByte();
                        } else {
                            values[i] = readUnsignedShortLE();
                        }
                    }
                    return new ClickHouseColumn(enumType, "v", enumType.name(), false, false, Collections.emptyList(), Collections.emptyList(), new ClickHouseEnum(names, values));
                }
            case FixedString:
                {
                    int length = readVarInt(input);
                    return ClickHouseColumn.of("v", "FixedString(" + length + ")");
                }
            case IntervalHour:
            case IntervalMinute:
            case IntervalSecond:
            case IntervalDay:
            case IntervalMonth:
            case IntervalMicrosecond:
            case IntervalMillisecond:
            case IntervalNanosecond:
            case IntervalQuarter:
            case IntervalYear:
            case IntervalWeek:
                {
                    byte intervalKind = readByte();
                    type = ClickHouseDataType.intervalKind2Type.get(intervalKind);
                    if (type == null) {
                        throw new ClientException("Unsupported interval kind: " + intervalKind);
                    }
                    return ClickHouseColumn.of("v", type, false, 0, 0);
                }
            case JSON:
                {
                    byte serializationVersion = readByte();
                    int maxDynamicPaths = readVarInt(input);
                    byte maxDynamicTypes = readByte();
                    int numberOfTypedPaths = readVarInt(input);
                    StringBuilder typeDef = new StringBuilder(SB_INIT_SIZE);
                    typeDef.append("JSON(max_dynamic_paths=").append(maxDynamicPaths).append(",max_dynamic_types=").append(maxDynamicTypes).append(",");
                    for (int i = 0; i < numberOfTypedPaths; i++) {
                        // path
                        typeDef.append(readString(input)).append(' ');
                        ClickHouseColumn column = readDynamicData();
                        typeDef.append(column.getOriginalTypeName()).append(',');
                    }
                    int numberOfSkipPaths = readVarInt(input);
                    for (int i = 0; i < numberOfSkipPaths; i++) {
                        typeDef.append(readString(input)).append(',');
                    }
                    int numberOfPathRegexp = readVarInt(input);
                    for (int i = 0; i < numberOfPathRegexp; i++) {
                        typeDef.append(readString(input)).append(',');
                    }
                    typeDef.setLength(typeDef.length() - 1);
                    typeDef.append(')');
                    return ClickHouseColumn.of("v", typeDef.toString());
                }
            case LowCardinality:
                {
                    ClickHouseColumn column = readDynamicData();
                    return ClickHouseColumn.of("v", "LowCardinality(" + column.getOriginalTypeName() + ")");
                }
            case Map:
                {
                    ClickHouseColumn keyInfo = readDynamicData();
                    ClickHouseColumn valueInfo = readDynamicData();
                    return ClickHouseColumn.of("v", "Map(" + keyInfo.getOriginalTypeName() + "," + valueInfo.getOriginalTypeName() + ")");
                }
            case Nested:
                {
                    int size = readVarInt(input);
                    StringBuilder nested = new StringBuilder(SB_INIT_SIZE);
                    nested.append("Nested(");
                    for (int i = 0; i < size; i++) {
                        String name = readString(input);
                        nested.append(name).append(',');
                    }
                    nested.setLength(nested.length() - 1);
                    nested.append(')');
                    return ClickHouseColumn.of("v", nested.toString());
                }
            case Nullable:
                {
                    ClickHouseColumn column = readDynamicData();
                    return ClickHouseColumn.of("v", "Nullable(" + column.getOriginalTypeName() + ")");
                }
            case Time64:
                {
                    byte precision = readByte();
                    return ClickHouseColumn.of("v", "Time64(" + precision + ")");
                }
            case Variant:
                {
                    int variants = readVarInt(input);
                    StringBuilder variant = new StringBuilder(SB_INIT_SIZE);
                    variant.append("Variant(");
                    for (int i = 0; i < variants; i++) {
                        ClickHouseColumn column = readDynamicData();
                        variant.append(column.getOriginalTypeName()).append(',');
                    }
                    variant.setLength(variant.length() - 1);
                    variant.append(")");
                    return ClickHouseColumn.of("v", "Variant(" + variant + ")");
                }
            case AggregateFunction:
                throw new ClientException("Aggregate functions are not supported yet");
            case BFloat16:
                throw new ClientException("BFloat16 is not supported yet");
            default:
                return ClickHouseColumn.of("v", type, false, 0, 0);
        }
    }

    private static final ClickHouseColumn JSON_PLACEHOLDER_COL = ClickHouseColumn.parse("v Dynamic").get(0);

    private Map<String, Object> readJsonData(InputStream input, ClickHouseColumn column) throws IOException {
        int numOfPaths = readVarInt(input);
        if (numOfPaths == 0) {
            return Collections.emptyMap();
        }
        Map<String, Object> obj = new HashMap<>();
        final Map<String, ClickHouseColumn> predefinedColumns = column.getJsonPredefinedPaths();
        for (int i = 0; i < numOfPaths; i++) {
            String path = readString(input);
            ClickHouseColumn dataColumn = predefinedColumns == null ? JSON_PLACEHOLDER_COL : predefinedColumns.getOrDefault(path, JSON_PLACEHOLDER_COL);
            Object value = readValue(dataColumn);
            if (value == null && (lastDataColumn != null && lastDataColumn.getDataType() == ClickHouseDataType.Nothing)) {
                continue;
            }
            obj.put(path, value);
        }
        return obj;
    }
}
