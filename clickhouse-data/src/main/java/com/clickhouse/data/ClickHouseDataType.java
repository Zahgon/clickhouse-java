package com.clickhouse.data;

import com.clickhouse.data.value.ClickHouseGeoMultiPolygonValue;
import com.clickhouse.data.value.ClickHouseGeoPointValue;
import com.clickhouse.data.value.ClickHouseGeoPolygonValue;
import com.clickhouse.data.value.ClickHouseGeoRingValue;
import com.clickhouse.data.value.UnsignedByte;
import com.clickhouse.data.value.UnsignedInteger;
import com.clickhouse.data.value.UnsignedLong;
import com.clickhouse.data.value.UnsignedShort;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.sql.SQLType;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Basic ClickHouse data types.
 *
 * <p>
 * This list is based on the list of data type families returned by
 * {@code SELECT * FROM system.data_type_families}
 *
 * <p>
 * {@code LowCardinality} and {@code Nullable} are technically data types in
 * ClickHouse, but for the sake of this driver, we treat these data types as
 * modifiers for the underlying base data types.
 */
@SuppressWarnings("squid:S115")
public enum ClickHouseDataType implements SQLType {

    Bool(Boolean.class, false, false, true, 1, 1, 0, 0, 0, false, 0x2D, "BOOLEAN"),
    Date(LocalDate.class, false, false, false, 2, 10, 0, 0, 0, false, 0x0F),
    Date32(LocalDate.class, false, false, false, 4, 10, 0, 0, 0, false, 0x10),
    DateTime(LocalDateTime.class, true, false, false, 0, 29, 0, 0, 9, false, 0x11, "TIMESTAMP"),
    DateTime32(LocalDateTime.class, true, false, false, 4, 19, 0, 0, 0, false, 0x12),
    // we always write timezone as argument
    DateTime64(LocalDateTime.class, true, false, false, 8, 29, 3, 0, 9, false, 0x14),
    Enum(String.class, true, true, false, 0, 0, 0, 0, 0, false),
    Enum8(String.class, true, true, false, 1, 0, 0, 0, 0, false, 0x17, "ENUM"),
    Enum16(String.class, true, true, false, 2, 0, 0, 0, 0, false, 0x18),
    FixedString(String.class, true, true, false, 0, 0, 0, 0, 0, false, 0x16, "BINARY"),
    Int8(Byte.class, false, true, true, 1, 3, 0, 0, 0, false, 0x07, "BYTE", "INT1", "INT1 SIGNED", "TINYINT", "TINYINT SIGNED"),
    UInt8(UnsignedByte.class, false, true, false, 1, 3, 0, 0, 0, false, 0x01, "INT1 UNSIGNED", "TINYINT UNSIGNED"),
    Int16(Short.class, false, true, true, 2, 5, 0, 0, 0, false, 0x08, "SMALLINT", "SMALLINT SIGNED"),
    UInt16(UnsignedShort.class, false, true, false, 2, 5, 0, 0, 0, false, 0x02, "SMALLINT UNSIGNED", "YEAR"),
    Int32(Integer.class, false, true, true, 4, 10, 0, 0, 0, false, 0x09, "INT", "INT SIGNED", "INTEGER", "INTEGER SIGNED", "MEDIUMINT", "MEDIUMINT SIGNED"),
    // https://docs.oracle.com/javase/tutorial/java/nutsandbolts/datatypes.html#PageTitle
    UInt32(UnsignedInteger.class, false, true, false, 4, 10, 0, 0, 0, false, 0x03, "INT UNSIGNED", "INTEGER UNSIGNED", "MEDIUMINT UNSIGNED"),
    Int64(Long.class, false, true, true, 8, 19, 0, 0, 0, false, 0x0A, "BIGINT", "BIGINT SIGNED"),
    IntervalYear(Long.class, false, true, true, 8, 19, 0, 0, 0, false, 0x22),
    IntervalQuarter(Long.class, false, true, true, 8, 19, 0, 0, 0, false, 0x22),
    IntervalMonth(Long.class, false, true, true, 8, 19, 0, 0, 0, false, 0x22),
    IntervalWeek(Long.class, false, true, true, 8, 19, 0, 0, 0, false, 0x22),
    IntervalDay(Long.class, false, true, true, 8, 19, 0, 0, 0, false, 0x22),
    IntervalHour(Long.class, false, true, true, 8, 19, 0, 0, 0, false, 0x22),
    IntervalMinute(Long.class, false, true, true, 8, 19, 0, 0, 0, false, 0x22),
    IntervalSecond(Long.class, false, true, true, 8, 19, 0, 0, 0, false, 0x22),
    IntervalMicrosecond(Long.class, false, true, true, 8, 19, 0, 0, 0, false, 0x22),
    IntervalMillisecond(Long.class, false, true, true, 8, 19, 0, 0, 0, false, 0x22),
    IntervalNanosecond(Long.class, false, true, true, 8, 19, 0, 0, 0, false, 0x22),
    UInt64(UnsignedLong.class, false, true, false, 8, 20, 0, 0, 0, false, 0x04, "BIGINT UNSIGNED", "BIT", "SET"),
    Int128(BigInteger.class, false, true, true, 16, 39, 0, 0, 0, false, 0x0B),
    UInt128(BigInteger.class, false, true, false, 16, 39, 0, 0, 0, false, 0x05),
    Int256(BigInteger.class, false, true, true, 32, 77, 0, 0, 0, false, 0x0C),
    UInt256(BigInteger.class, false, true, false, 32, 78, 0, 0, 0, false, 0x06),
    Decimal(BigDecimal.class, true, false, true, 0, 76, 0, 0, 76, false, "DEC", "FIXED", "NUMERIC"),
    Decimal32(BigDecimal.class, true, false, true, 4, 9, 9, 0, 9, false, 0x19),
    Decimal64(BigDecimal.class, true, false, true, 8, 18, 18, 0, 18, false, 0x1A),
    Decimal128(BigDecimal.class, true, false, true, 16, 38, 38, 0, 38, false, 0x1B),
    Decimal256(BigDecimal.class, true, false, true, 32, 76, 20, 0, 76, false, 0x1C),
    BFloat16(Float.class, false, true, true, 2, 3, 0, 0, 16, false, 0x31),
    Float32(Float.class, false, true, true, 4, 12, 0, 0, 38, false, 0x0D, "FLOAT", "REAL", "SINGLE"),
    Float64(Double.class, false, true, true, 8, 22, 0, 0, 308, false, 0x0E, "DOUBLE", "DOUBLE PRECISION"),
    IPv4(Inet4Address.class, false, true, false, 4, 10, 0, 0, 0, false, 0x28, "INET4"),
    IPv6(Inet6Address.class, false, true, false, 16, 39, 0, 0, 0, false, 0x29, "INET6"),
    UUID(UUID.class, false, true, false, 16, 69, 0, 0, 0, false, 0x1D),
    // same as Tuple(Float64, Float64)
    Point(Object.class, false, true, true, 33, 0, 0, 0, 0, true),
    // same as Array(Ring)
    Polygon(Object.class, false, true, true, 0, 0, 0, 0, 0, true),
    // same as Array(Polygon)
    MultiPolygon(Object.class, false, true, true, 0, 0, 0, 0, 0, true),
    // same as Array(Point)
    Ring(Object.class, false, true, true, 0, 0, 0, 0, 0, true),
    // same as Array(Point)
    LineString(Object.class, false, true, true, 0, 0, 0, 0, 0, true),
    // same as Array(Ring)
    MultiLineString(Object.class, false, true, true, 0, 0, 0, 0, 0, true),
    JSON(Object.class, false, false, false, 0, 0, 0, 0, 0, true, 0x30),
    // (since = "CH 25.11")
    @Deprecated
    Object(Object.class, true, true, false, 0, 0, 0, 0, 0, true),
    String(String.class, false, true, false, 0, 0, 0, 0, 0, false, 0x15, "BINARY LARGE OBJECT", "BINARY VARYING", "BLOB", "BYTEA", "CHAR", "CHAR LARGE OBJECT", "CHAR VARYING", "CHARACTER", "CHARACTER LARGE OBJECT", "CHARACTER VARYING", "CLOB", "LONGBLOB", "LONGTEXT", "MEDIUMBLOB", "MEDIUMTEXT", "NATIONAL CHAR", "NATIONAL CHAR VARYING", "NATIONAL CHARACTER", "NATIONAL CHARACTER LARGE OBJECT", "NATIONAL CHARACTER VARYING", "NCHAR", "NCHAR LARGE OBJECT", "NCHAR VARYING", "NVARCHAR", "TEXT", "TINYBLOB", "TINYTEXT", "VARBINARY", "VARCHAR", "VARCHAR2"),
    Array(Object.class, true, true, false, 0, 0, 0, 0, 0, true, 0x1E),
    Map(Map.class, true, true, false, 0, 0, 0, 0, 0, true, 0x27),
    Nested(Object.class, true, true, false, 0, 0, 0, 0, 0, true, 0x2F),
    Tuple(List.class, true, true, false, 0, 0, 0, 0, 0, true, 0x1F),
    Nothing(Object.class, false, true, false, 0, 0, 0, 0, 0, true, 0x00),
    LowCardinality(Object.class, true, true, false, 0, 0, 0, 0, 0, true, 0x26),
    Nullable(Object.class, true, true, false, 0, 0, 0, 0, 0, true, 0x23),
    SimpleAggregateFunction(String.class, true, true, false, 0, 0, 0, 0, 0, false, 0x2E),
    // implementation-defined intermediate state
    AggregateFunction(String.class, true, true, false, 0, 0, 0, 0, 0, true),
    Variant(List.class, true, true, false, 0, 0, 0, 0, 0, true, 0x2A),
    Dynamic(Object.class, true, true, false, 0, 0, 0, 0, 0, true, 0x2B),
    // 0x33 for Time(Timezone)
    Time(LocalDateTime.class, true, false, false, 4, 9, 0, 0, 9, false, 0x32),
    // 0x35 for Time64(P, Timezone)
    Time64(LocalDateTime.class, true, false, false, 8, 9, 0, 0, 0, false, 0x34),
    QBit(Double.class, true, true, false, 0, 0, 0, 0, 0, false, 0x36),
    Geometry(Object.class, false, false, false, 0, 0, 0, 0, 0, true);

    public static final List<ClickHouseDataType> ORDERED_BY_RANGE_INT_TYPES = Collections.unmodifiableList(Arrays.asList(Int8, UInt8, Int16, UInt16, Int32, UInt32, Int64, UInt64, Int128, UInt128, Int256, UInt256));

    public static final List<ClickHouseDataType> ORDERED_BY_RANGE_DECIMAL_TYPES = Collections.unmodifiableList(Arrays.asList(Float32, Float64, Decimal32, Decimal64, Decimal128, Decimal256, Decimal));

    public static Map<Class<?>, Integer> buildVariantMapping(List<ClickHouseDataType> variantDataTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final Map<ClickHouseDataType, Set<Class<?>>> DATA_TYPE_TO_CLASS = dataTypeClassMap();

    static Map<ClickHouseDataType, Set<Class<?>>> dataTypeClassMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Set<Class<?>> setOf(Class<?>... args) {
        return Collections.unmodifiableSet(new HashSet<>(Arrays.stream(args).collect(Collectors.toList())));
    }

    public static final byte INTERVAL_BIN_TAG = 0x22;

    public static final byte NULLABLE_BIN_TAG = 0x23;

    public static final byte LOW_CARDINALITY_BIN_TAG = 0x26;

    public static final byte SET_BIN_TAG = 0x21;

    public static final byte CUSTOM_TYPE_BIN_TAG = 0x2C;

    public static final byte TUPLE_WITHOUT_NAMES_BIN_TAG = 0x1F;

    public static final byte TUPLE_WITH_NAMES_BIN_TAG = 0x20;

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getVendor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getVendorTypeNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum IntervalKind {

        Nanosecond(IntervalNanosecond, ChronoUnit.NANOS, 0x00),
        Microsecond(IntervalMicrosecond, ChronoUnit.MICROS, 0x01),
        Millisecond(IntervalMillisecond, ChronoUnit.MILLIS, 0x02),
        Second(IntervalSecond, ChronoUnit.SECONDS, 0x03),
        Minute(IntervalMinute, ChronoUnit.MINUTES, 0x04),
        Hour(IntervalHour, ChronoUnit.HOURS, 0x05),
        Day(IntervalDay, ChronoUnit.DAYS, 0x06),
        Week(IntervalWeek, ChronoUnit.WEEKS, 0x07),
        Month(IntervalMonth, ChronoUnit.MONTHS, 0x08),
        Quarter(IntervalQuarter, null, 0x09),
        // why 1A ?
        Year(IntervalYear, ChronoUnit.YEARS, 0x1A);

        private ClickHouseDataType intervalType;

        private TemporalUnit temporalUnit;

        byte tag;

        IntervalKind(ClickHouseDataType clickHouseDataType, TemporalUnit temporalUnit, int tag) {
            this.intervalType = clickHouseDataType;
            this.tag = (byte) tag;
            this.temporalUnit = temporalUnit;
        }

        public ClickHouseDataType getIntervalType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public byte getTag() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TemporalUnit getTemporalUnit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Immutable set(sorted) for all aliases.
     */
    public static final Set<String> allAliases;

    /**
     * Immutable mapping between name and type.
     */
    public static final Map<String, ClickHouseDataType> name2type;

    public static final Map<Byte, ClickHouseDataType> binTag2Type;

    public static final Map<Byte, ClickHouseDataType> intervalKind2Type;

    public static final Map<ClickHouseDataType, ClickHouseDataType.IntervalKind> intervalType2Kind;

    static {
        Set<String> set = new TreeSet<>();
        Map<String, ClickHouseDataType> map = new HashMap<>();
        String errorMsg = "[%s] is used by type [%s]";
        ClickHouseDataType used = null;
        for (ClickHouseDataType t : ClickHouseDataType.values()) {
            String name = t.name();
            if (!t.isCaseSensitive()) {
                name = name.toUpperCase();
            }
            used = map.put(name, t);
            if (used != null) {
                throw new IllegalStateException(java.lang.String.format(Locale.ROOT, errorMsg, name, used.name()));
            }
            // aliases are all case-insensitive
            for (String alias : t.aliases) {
                String aliasInUpperCase = alias.toUpperCase();
                set.add(aliasInUpperCase);
                used = map.put(aliasInUpperCase, t);
                if (used != null) {
                    throw new IllegalStateException(java.lang.String.format(Locale.ROOT, errorMsg, alias, used.name()));
                }
            }
        }
        allAliases = Collections.unmodifiableSet(set);
        name2type = Collections.unmodifiableMap(map);
        Map<Byte, ClickHouseDataType> tmpBinTag2Type = new HashMap<>();
        for (ClickHouseDataType type : ClickHouseDataType.values()) {
            tmpBinTag2Type.put(type.getBinTag(), type);
        }
        binTag2Type = Collections.unmodifiableMap(tmpBinTag2Type);
        Map<Byte, ClickHouseDataType> tmpIntervalKind2Type = new HashMap<>();
        Map<ClickHouseDataType, ClickHouseDataType.IntervalKind> tmpIntervalType2Kind = new HashMap<>();
        for (IntervalKind kind : IntervalKind.values()) {
            tmpIntervalKind2Type.put(kind.getTag(), kind.getIntervalType());
            tmpIntervalType2Kind.put(kind.getIntervalType(), kind);
        }
        intervalKind2Type = Collections.unmodifiableMap(tmpIntervalKind2Type);
        intervalType2Kind = Collections.unmodifiableMap(tmpIntervalType2Kind);
    }

    public static boolean isAlias(String typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("squid:S3776")
    public static List<String> match(String part) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean mayStartWith(String... prefixes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseDataType of(String typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<?> toObjectType(Class<?> javaClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<?> toWiderObjectType(Class<?> javaClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<?> toPrimitiveType(Class<?> javaClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<?> toWiderPrimitiveType(Class<?> javaClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Class<?> objectType;

    private final Class<?> widerObjectType;

    private final Class<?> primitiveType;

    private final Class<?> widerPrimitiveType;

    private final boolean parameter;

    private final boolean caseSensitive;

    private final boolean signed;

    private final List<String> aliases;

    private final int byteLength;

    private final int maxPrecision;

    private final int defaultScale;

    private final int minScale;

    private final int maxScale;

    private final boolean nestedType;

    private final byte binTag;

    /**
     * Default constructor.
     *
     * @param javaClass     Java class
     * @param parameter     whether supports parameter
     * @param caseSensitive whether the type is case sensitive
     * @param signed        whether it's signed data type
     * @param byteLength    length in byte
     * @param maxPrecision  maximum precision supported
     * @param defaultScale  default scale
     * @param minScale      minimum scale supported
     * @param maxScale      maximum scale supported
     * @param nestedType    whether it's a nested data type
     * @param aliases       list of aliases
     */
    @SuppressWarnings("squid:S107")
    ClickHouseDataType(Class<?> javaClass, boolean parameter, boolean caseSensitive, boolean signed, int byteLength, int maxPrecision, int defaultScale, int minScale, int maxScale, boolean nestedType, String... aliases) {
        this.objectType = toObjectType(javaClass);
        this.widerObjectType = !signed ? toWiderObjectType(javaClass) : this.objectType;
        this.primitiveType = toPrimitiveType(javaClass);
        this.widerPrimitiveType = !signed ? toWiderPrimitiveType(javaClass) : this.primitiveType;
        this.parameter = parameter;
        this.caseSensitive = caseSensitive;
        this.signed = signed;
        this.byteLength = byteLength;
        this.maxPrecision = maxPrecision;
        this.defaultScale = defaultScale;
        this.minScale = minScale;
        this.maxScale = maxScale;
        this.nestedType = nestedType;
        this.binTag = -1;
        if (aliases == null || aliases.length == 0) {
            this.aliases = Collections.emptyList();
        } else {
            this.aliases = Collections.unmodifiableList(Arrays.asList(aliases));
        }
    }

    ClickHouseDataType(Class<?> javaClass, boolean parameter, boolean caseSensitive, boolean signed, int byteLength, int maxPrecision, int defaultScale, int minScale, int maxScale, boolean nestedType, int binTag, String... aliases) {
        this.objectType = toObjectType(javaClass);
        this.widerObjectType = !signed ? toWiderObjectType(javaClass) : this.objectType;
        this.primitiveType = toPrimitiveType(javaClass);
        this.widerPrimitiveType = !signed ? toWiderPrimitiveType(javaClass) : this.primitiveType;
        this.parameter = parameter;
        this.caseSensitive = caseSensitive;
        this.signed = signed;
        this.byteLength = byteLength;
        this.maxPrecision = maxPrecision;
        this.defaultScale = defaultScale;
        this.minScale = minScale;
        this.maxScale = maxScale;
        this.nestedType = nestedType;
        this.binTag = (byte) binTag;
        if (aliases == null || aliases.length == 0) {
            this.aliases = Collections.emptyList();
        } else {
            this.aliases = Collections.unmodifiableList(Arrays.asList(aliases));
        }
    }

    public Class<?> getObjectClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getWiderObjectClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getPrimitiveClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getWiderPrimitiveClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCaseSensitive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNested() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSigned() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getAliases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getByteLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDefaultScale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinScale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxScale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte getBinTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
