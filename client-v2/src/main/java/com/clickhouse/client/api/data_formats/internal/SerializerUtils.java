package com.clickhouse.client.api.data_formats.internal;

import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.ClientException;
import com.clickhouse.client.api.serde.POJOFieldDeserializer;
import com.clickhouse.data.ClickHouseAggregateFunction;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.ClickHouseEnum;
import com.clickhouse.data.format.BinaryStreamUtils;
import com.clickhouse.data.value.ClickHouseBitmap;
import com.clickhouse.data.value.ClickHouseGeoMultiPolygonValue;
import com.clickhouse.data.value.ClickHouseGeoPointValue;
import com.clickhouse.data.value.ClickHouseGeoPolygonValue;
import com.clickhouse.data.value.ClickHouseGeoRingValue;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.UUID;
import java.util.stream.Collectors;
import static org.objectweb.asm.Opcodes.ACC_PUBLIC;
import static org.objectweb.asm.Opcodes.ALOAD;
import static org.objectweb.asm.Opcodes.CHECKCAST;
import static org.objectweb.asm.Opcodes.INVOKESPECIAL;
import static org.objectweb.asm.Opcodes.INVOKESTATIC;
import static org.objectweb.asm.Opcodes.INVOKEVIRTUAL;
import static org.objectweb.asm.Opcodes.RETURN;

public class SerializerUtils {

    public static void serializeData(OutputStream stream, Object value, ClickHouseColumn column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Map<Class<?>, ClickHouseColumn> PREDEFINED_TYPE_COLUMNS = getPredefinedTypeColumnsMap();

    private static Map<Class<?>, ClickHouseColumn> getPredefinedTypeColumnsMap() {
        HashMap<Class<?>, ClickHouseColumn> map = new HashMap<>();
        map.put(Void.class, ClickHouseColumn.of("v", "Nothing"));
        map.put(Boolean.class, ClickHouseColumn.of("v", "Bool"));
        map.put(Byte.class, ClickHouseColumn.of("v", "Int8"));
        map.put(Short.class, ClickHouseColumn.of("v", "Int16"));
        map.put(Integer.class, ClickHouseColumn.of("v", "Int32"));
        map.put(Long.class, ClickHouseColumn.of("v", "Int64"));
        map.put(BigInteger.class, ClickHouseColumn.of("v", "Int256"));
        map.put(Float.class, ClickHouseColumn.of("v", "Float32"));
        map.put(Double.class, ClickHouseColumn.of("v", "Float64"));
        map.put(UUID.class, ClickHouseColumn.of("v", "UUID"));
        map.put(Inet4Address.class, ClickHouseColumn.of("v", "IPv4"));
        map.put(Inet6Address.class, ClickHouseColumn.of("v", "IPv6"));
        map.put(String.class, ClickHouseColumn.of("v", "String"));
        map.put(LocalDate.class, ClickHouseColumn.of("v", "Date32"));
        map.put(Duration.class, ClickHouseColumn.of("v", "IntervalNanosecond"));
        map.put(Period.class, ClickHouseColumn.of("v", "IntervalDay"));
        map.put(ClickHouseGeoPointValue.class, ClickHouseColumn.of("v", "Point"));
        map.put(ClickHouseGeoRingValue.class, ClickHouseColumn.of("v", "Ring"));
        map.put(ClickHouseGeoPolygonValue.class, ClickHouseColumn.of("v", "Polygon"));
        map.put(ClickHouseGeoMultiPolygonValue.class, ClickHouseColumn.of("v", "MultiPolygon"));
        map.put(boolean[].class, ClickHouseColumn.of("v", "Array(Bool)"));
        map.put(boolean[][].class, ClickHouseColumn.of("v", "Array(Array(Bool))"));
        map.put(boolean[][][].class, ClickHouseColumn.of("v", "Array(Array(Array(Bool)))"));
        map.put(byte[].class, ClickHouseColumn.of("v", "Array(Int8)"));
        map.put(byte[][].class, ClickHouseColumn.of("v", "Array(Array(Int8))"));
        map.put(byte[][][].class, ClickHouseColumn.of("v", "Array(Array(Array(Int8)))"));
        map.put(short[].class, ClickHouseColumn.of("v", "Array(Int16)"));
        map.put(short[][].class, ClickHouseColumn.of("v", "Array(Array(Int16))"));
        map.put(short[][][].class, ClickHouseColumn.of("v", "Array(Array(Array(Int16)))"));
        map.put(int[].class, ClickHouseColumn.of("v", "Array(Int32)"));
        map.put(int[][].class, ClickHouseColumn.of("v", "Array(Array(Int32))"));
        map.put(int[][][].class, ClickHouseColumn.of("v", "Array(Array(Array(Int32)))"));
        map.put(long[].class, ClickHouseColumn.of("v", "Array(Int64)"));
        map.put(long[][].class, ClickHouseColumn.of("v", "Array(Array(Int64))"));
        map.put(long[][][].class, ClickHouseColumn.of("v", "Array(Array(Array(Int64)))"));
        map.put(float[].class, ClickHouseColumn.of("v", "Array(Float32)"));
        map.put(float[][].class, ClickHouseColumn.of("v", "Array(Array(Float32))"));
        map.put(float[][][].class, ClickHouseColumn.of("v", "Array(Array(Array(Float32)))"));
        map.put(double[].class, ClickHouseColumn.of("v", "Array(Float64)"));
        map.put(double[][].class, ClickHouseColumn.of("v", "Array(Array(Float64))"));
        map.put(double[][][].class, ClickHouseColumn.of("v", "Array(Array(Array(Float64)))"));
        return Collections.unmodifiableMap(map);
    }

    public static ClickHouseColumn valueToColumnForDynamicType(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns null if cannot convert
    // The problem here is that >2-dimensional array would require traversing all value
    // to detect correct depth. Consider this example
    // int[][] {
    //      null
    //      {   }
    //      { 0, 1, 2 }
    // In this case we need to find max depth.
    private static ClickHouseColumn listValue2Column(Object value) {
        ClickHouseColumn column = PREDEFINED_TYPE_COLUMNS.get(value.getClass());
        if (column != null) {
            return column;
        }
        if (value instanceof List<?> || (value.getClass().isArray())) {
            Stack<Object[]> arrays = new Stack<>();
            arrays.push(new Object[] { value, 1 });
            int maxDepth = 0;
            boolean hasNulls = false;
            ClickHouseColumn arrayBaseColumn = null;
            StringBuilder typeStr = new StringBuilder();
            int insertPos = 0;
            while (!arrays.isEmpty()) {
                Object[] arr = arrays.pop();
                int depth = (Integer) arr[1];
                if (depth > maxDepth) {
                    maxDepth = depth;
                    typeStr.insert(insertPos, "Array()");
                    insertPos += 6;
                }
                boolean isArray = arr[0].getClass().isArray();
                List<?> list = isArray ? null : ((List<?>) arr[0]);
                int len = isArray ? Array.getLength(arr[0]) : list.size();
                for (int i = 0; i < len; i++) {
                    Object item = isArray ? Array.get(arr[0], i) : list.get(i);
                    if (!hasNulls && item == null) {
                        hasNulls = true;
                    } else if (item != null && (item instanceof List<?> || item.getClass().isArray())) {
                        arrays.push(new Object[] { item, depth + 1 });
                    } else if (arrayBaseColumn == null && item != null) {
                        arrayBaseColumn = PREDEFINED_TYPE_COLUMNS.get(item.getClass());
                        if (arrayBaseColumn == null) {
                            throw new ClientException("Cannot serialize " + item.getClass() + " as array element");
                        }
                    }
                }
                if (arrayBaseColumn != null) {
                    if (hasNulls) {
                        typeStr.insert(insertPos, "Nullable()");
                        insertPos += 9;
                    }
                    typeStr.insert(insertPos, arrayBaseColumn.getOriginalTypeName());
                    break;
                }
            }
            column = ClickHouseColumn.of("v", typeStr.toString());
        } else {
            column = null;
        }
        return column;
    }

    private static ClickHouseColumn enumValue2Column(Enum<?> enumValue) {
        ClickHouseEnum clickHouseEnum = ClickHouseEnum.of(enumValue.getClass());
        return new ClickHouseColumn(clickHouseEnum.size() > 127 ? ClickHouseDataType.Enum16 : ClickHouseDataType.Enum8, "v", "Enum16", false, false, Collections.emptyList(), Collections.emptyList(), clickHouseEnum);
    }

    public static void writeDynamicTypeTag(OutputStream stream, ClickHouseColumn typeColumn) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void serializeArrayData(OutputStream stream, Object value, ClickHouseColumn column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void serializeTupleData(OutputStream stream, Object value, ClickHouseColumn column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void serializeMapData(OutputStream stream, Object value, ClickHouseColumn column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void serializePrimitiveData(OutputStream stream, Object value, ClickHouseColumn column) throws IOException {
        //Handle null values
        if (value == null && column.isNullable()) {
            //Only nullable columns can have null values
            BinaryStreamUtils.writeNull(stream);
            return;
        }
        //Serialize the value to the stream based on the type
        switch(column.getDataType()) {
            case Int8:
                BinaryStreamUtils.writeInt8(stream, convertToInteger(value));
                break;
            case Int16:
                BinaryStreamUtils.writeInt16(stream, convertToInteger(value));
                break;
            case Int32:
                BinaryStreamUtils.writeInt32(stream, convertToInteger(value));
                break;
            case Int64:
                BinaryStreamUtils.writeInt64(stream, convertToLong(value));
                break;
            case Int128:
                BinaryStreamUtils.writeInt128(stream, convertToBigInteger(value));
                break;
            case Int256:
                BinaryStreamUtils.writeInt256(stream, convertToBigInteger(value));
                break;
            case UInt8:
                BinaryStreamUtils.writeUnsignedInt8(stream, convertToInteger(value));
                break;
            case UInt16:
                BinaryStreamUtils.writeUnsignedInt16(stream, convertToInteger(value));
                break;
            case UInt32:
                BinaryStreamUtils.writeUnsignedInt32(stream, convertToLong(value));
                break;
            case UInt64:
                BinaryStreamUtils.writeUnsignedInt64(stream, convertToLong(value));
                break;
            case UInt128:
                BinaryStreamUtils.writeUnsignedInt128(stream, convertToBigInteger(value));
                break;
            case UInt256:
                BinaryStreamUtils.writeUnsignedInt256(stream, convertToBigInteger(value));
                break;
            case Float32:
                BinaryStreamUtils.writeFloat32(stream, (float) value);
                break;
            case Float64:
                BinaryStreamUtils.writeFloat64(stream, (double) value);
                break;
            case Decimal:
            case Decimal32:
            case Decimal64:
            case Decimal128:
            case Decimal256:
                BinaryStreamUtils.writeDecimal(stream, convertToBigDecimal(value), column.getPrecision(), column.getScale());
                break;
            case Bool:
                BinaryStreamUtils.writeBoolean(stream, (Boolean) value);
                break;
            case String:
                BinaryStreamUtils.writeString(stream, convertToString(value));
                break;
            case FixedString:
                BinaryStreamUtils.writeFixedString(stream, convertToString(value), column.getPrecision());
                break;
            case Date:
                // TODO: check
                writeDate(stream, value, ZoneId.of("UTC"));
                break;
            case Date32:
                // TODO: check
                writeDate32(stream, value, ZoneId.of("UTC"));
                break;
            case DateTime:
                {
                    ZoneId zoneId = column.getTimeZone() == null ? ZoneId.of("UTC") : column.getTimeZone().toZoneId();
                    writeDateTime(stream, value, zoneId);
                    break;
                }
            case DateTime64:
                {
                    ZoneId zoneId = column.getTimeZone() == null ? ZoneId.of("UTC") : column.getTimeZone().toZoneId();
                    writeDateTime64(stream, value, column.getScale(), zoneId);
                    break;
                }
            case Time:
                BinaryStreamUtils.writeInt32(stream, convertToInteger(value));
                break;
            case Time64:
                serializeTime64(stream, value);
                break;
            case UUID:
                BinaryStreamUtils.writeUuid(stream, (UUID) value);
                break;
            case Enum8:
            case Enum16:
                serializeEnumData(stream, column, value);
                break;
            case IPv4:
                BinaryStreamUtils.writeInet4Address(stream, (Inet4Address) value);
                break;
            case IPv6:
                BinaryStreamUtils.writeInet6Address(stream, (Inet6Address) value);
                break;
            case JSON:
                serializeJSON(stream, value);
                break;
            case IntervalNanosecond:
            case IntervalMicrosecond:
            case IntervalMillisecond:
            case IntervalSecond:
            case IntervalMinute:
            case IntervalHour:
            case IntervalDay:
            case IntervalWeek:
            case IntervalMonth:
            case IntervalQuarter:
            case IntervalYear:
                serializeInterval(stream, column, value);
                break;
            case Nothing:
                // no value is expected to be written. Used mainly for Dynamic when NULL
                break;
            default:
                throw new UnsupportedOperationException("Unsupported data type: " + column.getDataType());
        }
    }

    public static void serializeInterval(OutputStream stream, ClickHouseColumn column, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void serializeTime64(OutputStream stream, Object value) throws IOException {
        if (value instanceof BigInteger) {
            BinaryStreamUtils.writeUnsignedInt64(stream, (BigInteger) value);
        } else if (value instanceof Long) {
            BinaryStreamUtils.writeUnsignedInt64(stream, (Long) value);
        } else if (value instanceof Instant) {
            BinaryStreamUtils.writeUnsignedInt64(stream, BigInteger.valueOf(((Instant) value).getEpochSecond() * 1_000_000_000L).add(BigInteger.valueOf(((Instant) value).getNano())));
        } else {
            throw new UnsupportedOperationException("Cannot convert " + value.getClass() + " to Time64");
        }
    }

    public static void serializeEnumData(OutputStream stream, ClickHouseColumn column, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void serializeJSON(OutputStream stream, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void serializerVariant(OutputStream out, ClickHouseColumn column, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final ClickHouseColumn GEO_POINT_TUPLE = ClickHouseColumn.parse("geopoint Tuple(Float64, Float64)").get(0);

    private static final ClickHouseColumn GEO_RING_ARRAY = ClickHouseColumn.parse("georing Array(Tuple(Float64, Float64))").get(0);

    private static final ClickHouseColumn GEO_POLYGON_ARRAY = ClickHouseColumn.parse("geopolygin Array(Array(Tuple(Float64, Float64)))").get(0);

    private static final ClickHouseColumn GEO_MULTI_POLYGON_ARRAY = ClickHouseColumn.parse("geomultipolygin Array(Array(Array(Tuple(Float64, Float64))))").get(0);

    public static void serializeAggregateFunction(OutputStream stream, Object value, ClickHouseColumn column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Integer convertToInteger(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Long convertToLong(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger convertToBigInteger(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal convertToBigDecimal(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Enum<T>> Set<T> parseEnumList(String value, Class<T> enumType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean numberToBoolean(Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean convertToBoolean(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<?> convertArrayValueToList(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static POJOFieldDeserializer compilePOJOSetter(Method setterMethod, ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void binaryReaderMethodForType(MethodVisitor mv, Class<?> targetType, ClickHouseDataType dataType) {
        String readerMethod = null;
        String readerMethodReturnType = null;
        int convertOpcode = -1;
        switch(dataType) {
            case Int8:
                readerMethod = "readByte";
                readerMethodReturnType = Type.getDescriptor(byte.class);
                break;
            case UInt8:
                readerMethod = "readUnsignedByte";
                readerMethodReturnType = Type.getDescriptor(short.class);
                break;
            case Int16:
                readerMethod = "readShortLE";
                readerMethodReturnType = Type.getDescriptor(short.class);
                break;
            case UInt16:
                readerMethod = "readUnsignedShortLE";
                readerMethodReturnType = Type.getDescriptor(int.class);
                convertOpcode = intToOpcode(targetType);
                break;
            case Int32:
                readerMethod = "readIntLE";
                readerMethodReturnType = Type.getDescriptor(int.class);
                convertOpcode = intToOpcode(targetType);
                break;
            case UInt32:
                readerMethod = "readUnsignedIntLE";
                readerMethodReturnType = Type.getDescriptor(long.class);
                convertOpcode = longToOpcode(targetType);
                break;
            case Int64:
                readerMethod = "readLongLE";
                readerMethodReturnType = Type.getDescriptor(long.class);
                convertOpcode = longToOpcode(targetType);
                break;
            case Float32:
                readerMethod = "readFloatLE";
                readerMethodReturnType = Type.getDescriptor(float.class);
                convertOpcode = floatToOpcode(targetType);
                break;
            case Float64:
                readerMethod = "readDoubleLE";
                readerMethodReturnType = Type.getDescriptor(double.class);
                convertOpcode = doubleToOpcode(targetType);
                break;
            case Enum8:
                readerMethod = "readByte";
                readerMethodReturnType = Type.getDescriptor(byte.class);
                break;
            case Enum16:
                readerMethod = "readShortLE";
                readerMethodReturnType = Type.getDescriptor(short.class);
                break;
            case Bool:
                readerMethod = "readByte";
                readerMethodReturnType = Type.getDescriptor(byte.class);
                break;
            default:
                throw new ClientException("Column type '" + dataType + "' cannot be set to a primitive type '" + targetType + "'");
        }
        mv.visitMethodInsn(INVOKEVIRTUAL, Type.getInternalName(BinaryStreamReader.class), readerMethod, "()" + readerMethodReturnType, false);
        if (convertOpcode != -1) {
            mv.visitInsn(convertOpcode);
        }
    }

    private static int intToOpcode(Class<?> targetType) {
        if (targetType == short.class) {
            return Opcodes.I2S;
        } else if (targetType == long.class) {
            return Opcodes.I2L;
        } else if (targetType == byte.class) {
            return Opcodes.I2B;
        } else if (targetType == char.class) {
            return Opcodes.I2C;
        } else if (targetType == float.class) {
            return Opcodes.I2F;
        } else if (targetType == double.class) {
            return Opcodes.I2D;
        }
        return -1;
    }

    private static int longToOpcode(Class<?> targetType) {
        if (targetType == int.class) {
            return Opcodes.L2I;
        } else if (targetType == float.class) {
            return Opcodes.L2F;
        } else if (targetType == double.class) {
            return Opcodes.L2D;
        }
        return -1;
    }

    private static int floatToOpcode(Class<?> targetType) {
        if (targetType == int.class) {
            return Opcodes.F2I;
        } else if (targetType == long.class) {
            return Opcodes.F2L;
        } else if (targetType == double.class) {
            return Opcodes.F2D;
        }
        return -1;
    }

    private static int doubleToOpcode(Class<?> targetType) {
        if (targetType == int.class) {
            return Opcodes.D2I;
        } else if (targetType == long.class) {
            return Opcodes.D2L;
        } else if (targetType == float.class) {
            return Opcodes.D2F;
        }
        return -1;
    }

    public static class DynamicClassLoader extends ClassLoader {

        public DynamicClassLoader(ClassLoader classLoader) {
            super(classLoader);
        }

        public Class<?> defineClass(String name, byte[] code) throws ClassNotFoundException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static void writeVarInt(OutputStream output, long value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeNull(OutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeNonNull(OutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeBoolean(OutputStream output, boolean value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDate(OutputStream output, Object value, ZoneId targetTz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDate32(OutputStream output, Object value, ZoneId targetTz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDateTime32(OutputStream output, Object value, ZoneId targetTz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDateTime(OutputStream output, Object value, ZoneId targetTz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDateTime64(OutputStream output, Object value, int scale, ZoneId targetTz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
