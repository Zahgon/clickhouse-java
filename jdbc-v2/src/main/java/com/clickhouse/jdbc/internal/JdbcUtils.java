package com.clickhouse.jdbc.internal;

import com.clickhouse.client.api.DataTypeUtils;
import com.clickhouse.client.api.data_formats.internal.BinaryStreamReader;
import com.clickhouse.client.api.data_formats.internal.InetAddressConverter;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.Tuple;
import com.clickhouse.jdbc.types.Array;
import com.google.common.collect.ImmutableMap;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.sql.Date;
import java.sql.JDBCType;
import java.sql.SQLException;
import java.sql.SQLType;
import java.sql.Time;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.time.temporal.TemporalAccessor;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.TreeMap;
import java.util.UUID;
import java.util.function.Function;

public class JdbcUtils {

    //Define a map to store the mapping between ClickHouse data types and SQL data types
    public static final Map<ClickHouseDataType, SQLType> CLICKHOUSE_TO_SQL_TYPE_MAP = generateTypeMap();

    public static final Map<String, SQLType> CLICKHOUSE_TYPE_NAME_TO_SQL_TYPE_MAP = Collections.unmodifiableMap(generateTypeMap().entrySet().stream().collect(HashMap::new, (map, entry) -> map.put(entry.getKey().name(), entry.getValue()), HashMap::putAll));

    private static Map<ClickHouseDataType, SQLType> generateTypeMap() {
        // TreeMap is used to sort the keys in natural order so FixedString will be before String :-) (type match should be more accurate)
        Map<ClickHouseDataType, SQLType> map = new TreeMap<>();
        map.put(ClickHouseDataType.Int8, JDBCType.TINYINT);
        map.put(ClickHouseDataType.Int16, JDBCType.SMALLINT);
        map.put(ClickHouseDataType.Int32, JDBCType.INTEGER);
        map.put(ClickHouseDataType.Int64, JDBCType.BIGINT);
        map.put(ClickHouseDataType.Int128, JDBCType.NUMERIC);
        map.put(ClickHouseDataType.Int256, JDBCType.NUMERIC);
        map.put(ClickHouseDataType.UInt8, JDBCType.SMALLINT);
        map.put(ClickHouseDataType.UInt16, JDBCType.INTEGER);
        map.put(ClickHouseDataType.UInt32, JDBCType.BIGINT);
        map.put(ClickHouseDataType.UInt64, JDBCType.NUMERIC);
        map.put(ClickHouseDataType.UInt128, JDBCType.NUMERIC);
        map.put(ClickHouseDataType.UInt256, JDBCType.NUMERIC);
        map.put(ClickHouseDataType.Float32, JDBCType.FLOAT);
        map.put(ClickHouseDataType.Float64, JDBCType.DOUBLE);
        map.put(ClickHouseDataType.BFloat16, JDBCType.FLOAT);
        map.put(ClickHouseDataType.Bool, JDBCType.BOOLEAN);
        map.put(ClickHouseDataType.Decimal, JDBCType.DECIMAL);
        map.put(ClickHouseDataType.Decimal32, JDBCType.DECIMAL);
        map.put(ClickHouseDataType.Decimal64, JDBCType.DECIMAL);
        map.put(ClickHouseDataType.Decimal128, JDBCType.DECIMAL);
        map.put(ClickHouseDataType.Decimal256, JDBCType.DECIMAL);
        map.put(ClickHouseDataType.String, JDBCType.VARCHAR);
        map.put(ClickHouseDataType.FixedString, JDBCType.VARCHAR);
        map.put(ClickHouseDataType.Enum, JDBCType.VARCHAR);
        map.put(ClickHouseDataType.Enum8, JDBCType.VARCHAR);
        map.put(ClickHouseDataType.Enum16, JDBCType.VARCHAR);
        map.put(ClickHouseDataType.Date, JDBCType.DATE);
        map.put(ClickHouseDataType.Date32, JDBCType.DATE);
        map.put(ClickHouseDataType.DateTime, JDBCType.TIMESTAMP);
        map.put(ClickHouseDataType.DateTime32, JDBCType.TIMESTAMP);
        map.put(ClickHouseDataType.DateTime64, JDBCType.TIMESTAMP);
        map.put(ClickHouseDataType.Time, JDBCType.TIME);
        map.put(ClickHouseDataType.Time64, JDBCType.TIME);
        map.put(ClickHouseDataType.Array, JDBCType.ARRAY);
        map.put(ClickHouseDataType.Nested, JDBCType.ARRAY);
        map.put(ClickHouseDataType.Map, JDBCType.OTHER);
        map.put(ClickHouseDataType.Point, JDBCType.ARRAY);
        map.put(ClickHouseDataType.Ring, JDBCType.ARRAY);
        map.put(ClickHouseDataType.Polygon, JDBCType.ARRAY);
        map.put(ClickHouseDataType.LineString, JDBCType.ARRAY);
        map.put(ClickHouseDataType.MultiPolygon, JDBCType.ARRAY);
        map.put(ClickHouseDataType.MultiLineString, JDBCType.ARRAY);
        map.put(ClickHouseDataType.Geometry, JDBCType.ARRAY);
        map.put(ClickHouseDataType.Tuple, JDBCType.OTHER);
        map.put(ClickHouseDataType.Nothing, JDBCType.OTHER);
        map.put(ClickHouseDataType.UUID, JDBCType.OTHER);
        map.put(ClickHouseDataType.IPv6, JDBCType.OTHER);
        map.put(ClickHouseDataType.IPv4, JDBCType.OTHER);
        map.put(ClickHouseDataType.IntervalNanosecond, JDBCType.BIGINT);
        map.put(ClickHouseDataType.IntervalMillisecond, JDBCType.BIGINT);
        map.put(ClickHouseDataType.IntervalMicrosecond, JDBCType.BIGINT);
        map.put(ClickHouseDataType.IntervalSecond, JDBCType.BIGINT);
        map.put(ClickHouseDataType.IntervalMinute, JDBCType.BIGINT);
        map.put(ClickHouseDataType.IntervalHour, JDBCType.BIGINT);
        map.put(ClickHouseDataType.IntervalDay, JDBCType.BIGINT);
        map.put(ClickHouseDataType.IntervalMonth, JDBCType.BIGINT);
        map.put(ClickHouseDataType.IntervalWeek, JDBCType.BIGINT);
        map.put(ClickHouseDataType.IntervalQuarter, JDBCType.BIGINT);
        map.put(ClickHouseDataType.IntervalYear, JDBCType.BIGINT);
        map.put(ClickHouseDataType.JSON, JDBCType.OTHER);
        map.put(ClickHouseDataType.Object, JDBCType.OTHER);
        map.put(ClickHouseDataType.LowCardinality, JDBCType.OTHER);
        map.put(ClickHouseDataType.Nullable, JDBCType.OTHER);
        map.put(ClickHouseDataType.SimpleAggregateFunction, JDBCType.OTHER);
        map.put(ClickHouseDataType.AggregateFunction, JDBCType.OTHER);
        map.put(ClickHouseDataType.Variant, JDBCType.OTHER);
        map.put(ClickHouseDataType.Dynamic, JDBCType.OTHER);
        map.put(ClickHouseDataType.QBit, JDBCType.OTHER);
        return ImmutableMap.copyOf(map);
    }

    public static final Map<SQLType, Class<?>> SQL_TYPE_TO_CLASS_MAP = generateClassMap();

    private static Map<SQLType, Class<?>> generateClassMap() {
        Map<SQLType, Class<?>> map = new HashMap<>();
        map.put(JDBCType.CHAR, String.class);
        map.put(JDBCType.VARCHAR, String.class);
        map.put(JDBCType.LONGVARCHAR, String.class);
        map.put(JDBCType.NUMERIC, java.math.BigInteger.class);
        map.put(JDBCType.DECIMAL, java.math.BigDecimal.class);
        map.put(JDBCType.BIT, Boolean.class);
        map.put(JDBCType.BOOLEAN, Boolean.class);
        map.put(JDBCType.TINYINT, Byte.class);
        map.put(JDBCType.SMALLINT, Short.class);
        map.put(JDBCType.INTEGER, Integer.class);
        map.put(JDBCType.BIGINT, Long.class);
        map.put(JDBCType.REAL, Float.class);
        map.put(JDBCType.FLOAT, Float.class);
        map.put(JDBCType.DOUBLE, Double.class);
        map.put(JDBCType.BINARY, byte[].class);
        map.put(JDBCType.VARBINARY, byte[].class);
        map.put(JDBCType.LONGVARBINARY, byte[].class);
        map.put(JDBCType.DATE, Date.class);
        map.put(JDBCType.TIME, java.sql.Time.class);
        map.put(JDBCType.TIMESTAMP, java.sql.Timestamp.class);
        map.put(JDBCType.TIME_WITH_TIMEZONE, java.sql.Time.class);
        map.put(JDBCType.TIMESTAMP_WITH_TIMEZONE, java.sql.Timestamp.class);
        map.put(JDBCType.CLOB, java.sql.Clob.class);
        map.put(JDBCType.BLOB, java.sql.Blob.class);
        map.put(JDBCType.ARRAY, java.sql.Array.class);
        map.put(JDBCType.STRUCT, java.sql.Struct.class);
        map.put(JDBCType.REF, java.sql.Ref.class);
        map.put(JDBCType.DATALINK, java.net.URL.class);
        map.put(JDBCType.ROWID, java.sql.RowId.class);
        map.put(JDBCType.NCHAR, String.class);
        map.put(JDBCType.NVARCHAR, String.class);
        map.put(JDBCType.LONGNVARCHAR, String.class);
        map.put(JDBCType.NCLOB, java.sql.NClob.class);
        map.put(JDBCType.SQLXML, java.sql.SQLXML.class);
        return ImmutableMap.copyOf(map);
    }

    public static final Set<ClickHouseDataType> INVALID_TARGET_TYPES = EnumSet.of(ClickHouseDataType.Nested, ClickHouseDataType.Enum8, ClickHouseDataType.Enum16, ClickHouseDataType.Enum, ClickHouseDataType.Tuple, ClickHouseDataType.Map, ClickHouseDataType.Nothing, ClickHouseDataType.Nullable, ClickHouseDataType.Variant);

    public static final Map<ClickHouseDataType, Class<?>> DATA_TYPE_CLASS_MAP = getDataTypeClassMap();

    private static Map<ClickHouseDataType, Class<?>> getDataTypeClassMap() {
        Map<ClickHouseDataType, Class<?>> map = new HashMap<>();
        for (Map.Entry<ClickHouseDataType, SQLType> e : CLICKHOUSE_TO_SQL_TYPE_MAP.entrySet()) {
            if (e.getValue().equals(JDBCType.OTHER)) {
                switch(e.getKey()) {
                    case Point:
                        map.put(e.getKey(), double[].class);
                        break;
                    case LineString:
                    case Ring:
                        map.put(e.getKey(), double[][].class);
                        break;
                    case Polygon:
                    case MultiLineString:
                        map.put(e.getKey(), double[][][].class);
                        break;
                    case MultiPolygon:
                        map.put(e.getKey(), double[][][][].class);
                        break;
                    case UUID:
                        map.put(e.getKey(), UUID.class);
                        break;
                    case IPv4:
                    case IPv6:
                    // should be mapped to Object because require conversion.
                    default:
                        map.put(e.getKey(), Object.class);
                }
            } else if (e.getValue().equals(JDBCType.STRUCT)) {
                map.put(e.getKey(), Object.class);
            } else {
                map.put(e.getKey(), SQL_TYPE_TO_CLASS_MAP.get(e.getValue()));
            }
        }
        return map;
    }

    public static final Map<SQLType, ClickHouseDataType> SQL_TO_CLICKHOUSE_TYPE_MAP = createSQLToClickHouseDataTypeMap();

    private static Map<SQLType, ClickHouseDataType> createSQLToClickHouseDataTypeMap() {
        Map<SQLType, ClickHouseDataType> map = new HashMap<>();
        map.put(JDBCType.TINYINT, ClickHouseDataType.Int8);
        map.put(JDBCType.SMALLINT, ClickHouseDataType.Int16);
        map.put(JDBCType.INTEGER, ClickHouseDataType.Int32);
        map.put(JDBCType.BIGINT, ClickHouseDataType.Int64);
        map.put(JDBCType.FLOAT, ClickHouseDataType.Float32);
        map.put(JDBCType.REAL, ClickHouseDataType.Float32);
        map.put(JDBCType.DOUBLE, ClickHouseDataType.Float64);
        map.put(JDBCType.BOOLEAN, ClickHouseDataType.Bool);
        map.put(JDBCType.DATE, ClickHouseDataType.Date32);
        map.put(JDBCType.TIME, ClickHouseDataType.Time);
        map.put(JDBCType.TIMESTAMP, ClickHouseDataType.DateTime64);
        map.put(JDBCType.TIMESTAMP_WITH_TIMEZONE, ClickHouseDataType.DateTime64);
        map.put(JDBCType.BINARY, ClickHouseDataType.String);
        map.put(JDBCType.VARBINARY, ClickHouseDataType.String);
        map.put(JDBCType.LONGVARBINARY, ClickHouseDataType.String);
        map.put(JDBCType.CHAR, ClickHouseDataType.String);
        map.put(JDBCType.NCHAR, ClickHouseDataType.String);
        map.put(JDBCType.VARCHAR, ClickHouseDataType.String);
        map.put(JDBCType.LONGNVARCHAR, ClickHouseDataType.String);
        map.put(JDBCType.NVARCHAR, ClickHouseDataType.String);
        map.put(JDBCType.DECIMAL, ClickHouseDataType.Decimal32);
        map.put(JDBCType.ARRAY, ClickHouseDataType.Array);
        return Collections.unmodifiableMap(map);
    }

    public static SQLType convertToSqlType(ClickHouseDataType clickhouseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<?> convertToJavaClass(ClickHouseDataType clickhouseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Class<?> unwrapPrimitiveType(Class<?> type) {
        if (type == int.class) {
            return Integer.class;
        } else if (type == long.class) {
            return Long.class;
        } else if (type == boolean.class) {
            return Boolean.class;
        } else if (type == float.class) {
            return Float.class;
        } else if (type == double.class) {
            return Double.class;
        } else if (type == char.class) {
            return Character.class;
        } else if (type == byte.class) {
            return Byte.class;
        } else if (type == short.class) {
            return Short.class;
        }
        return type;
    }

    public static Object convert(Object value, Class<?> type) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object convert(Object value, Class<?> type, ClickHouseColumn column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object convertObject(Object value, Class<?> type, ClickHouseColumn column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T[] convertList(List<?> values, Class<T> type, int dimensions) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T[] convertArray(Object values, Class<T> type, int dimensions) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class ArrayProcessingCursor {

        private final Object targetArray;

        private final int size;

        private final Function<Integer, Object> valueGetter;

        private final int depth;

        public ArrayProcessingCursor(Object targetArray, Object srcArray, int size, int depth) {
            this.targetArray = targetArray;
            this.size = size;
            this.depth = depth;
            if (srcArray instanceof List<?>) {
                List<?> list = (List<?>) srcArray;
                this.valueGetter = list::get;
            } else {
                this.valueGetter = (i) -> java.lang.reflect.Array.get(srcArray, i);
            }
        }

        public Object getValue(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Object[] arrayToObjectArray(Object array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final String EMPTY_ARRAY_EXPR = "[]";

    public static final String EMPTY_MAP_EXPR = "{}";

    public static final String EMPTY_STRING_EXPR = "''";

    public static final String EMPTY_TUPLE_EXPR = "()";

    private static final byte[] UNHEX_PREFIX = "unhex('".getBytes(StandardCharsets.US_ASCII);

    private static final byte[] UNHEX_SUFFIX = "')".getBytes(StandardCharsets.US_ASCII);

    private static final byte[] HEX_ARRAY = "0123456789ABCDEF".getBytes(StandardCharsets.US_ASCII);

    public static String convertToUnhexExpression(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] decodeHexString(String hexString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
