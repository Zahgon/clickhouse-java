package com.clickhouse.data;

import java.io.IOException;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.Collection;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.Map.Entry;
import com.clickhouse.data.value.ClickHouseArrayValue;
import com.clickhouse.data.value.ClickHouseByteValue;
import com.clickhouse.data.value.ClickHouseIpv4Value;
import com.clickhouse.data.value.ClickHouseIpv6Value;

/**
 * Help class for dealing with values.
 */
@Deprecated
public final class ClickHouseValues {

    // 2^64
    public static final BigInteger BIGINT_HL_BOUNDARY = BigInteger.ONE.shiftLeft(64);

    public static final BigInteger BIGINT_SL_BOUNDARY = BigInteger.valueOf(Long.MAX_VALUE);

    public static final LocalDate DATE_ZERO = LocalDate.ofEpochDay(0L);

    public static final LocalDateTime DATETIME_ZERO = LocalDateTime.ofEpochSecond(0L, 0, ZoneOffset.UTC);

    public static final LocalTime TIME_ZERO = LocalTime.ofSecondOfDay(0L);

    public static final Object[] EMPTY_OBJECT_ARRAY = new Object[0];

    public static final Object[][] EMPTY_OBJECT_ARRAY2 = new Object[0][];

    public static final boolean[] EMPTY_BOOL_ARRAY = new boolean[0];

    public static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    public static final short[] EMPTY_SHORT_ARRAY = new short[0];

    public static final int[] EMPTY_INT_ARRAY = new int[0];

    public static final long[] EMPTY_LONG_ARRAY = new long[0];

    public static final float[] EMPTY_FLOAT_ARRAY = new float[0];

    public static final double[] EMPTY_DOUBLE_ARRAY = new double[0];

    public static final ClickHouseValue[] EMPTY_VALUES = new ClickHouseValue[0];

    public static final String EMPTY_ARRAY_EXPR = "[]";

    public static final String EMPTY_MAP_EXPR = "{}";

    public static final String EMPTY_STRING_EXPR = "''";

    public static final String EMPTY_TUPLE_EXPR = "()";

    public static final BigDecimal NANOS = new BigDecimal(BigInteger.TEN.pow(9));

    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static final DateTimeFormatter TIME_FORMATTER = new DateTimeFormatterBuilder().appendPattern("HH:mm:ss").appendFraction(ChronoField.NANO_OF_SECOND, 0, 9, true).toFormatter();

    public static final DateTimeFormatter DATETIME_FORMATTER = new DateTimeFormatterBuilder().appendPattern("yyyy-MM-dd HH:mm:ss").appendFraction(ChronoField.NANO_OF_SECOND, 0, 9, true).toFormatter();

    public static final TimeZone UTC_TIMEZONE = TimeZone.getTimeZone("UTC");

    public static final TimeZone SYS_TIMEZONE = TimeZone.getDefault();

    public static final ZoneId UTC_ZONE = UTC_TIMEZONE.toZoneId();

    public static final ZoneId SYS_ZONE = SYS_TIMEZONE.toZoneId();

    public static final String NULL_EXPR = "NULL";

    public static final String NAN_EXPR = "NaN";

    public static final String INF_EXPR = "Inf";

    public static final String NINF_EXPR = "-Inf";

    public static final String ERROR_INF_OR_NAN = "Infinite or NaN";

    public static final String ERROR_INVALID_POINT = "A point should have two and only two double values, but we got: ";

    public static final String ERROR_SINGLETON_ARRAY = "Only singleton array is allowed, but we got: ";

    public static final String ERROR_SINGLETON_COLLECTION = "Only singleton collection is allowed, but we got: ";

    public static final String ERROR_SINGLETON_MAP = "Only singleton map is allowed, but we got: ";

    public static final String PARAM_PRECISION = "precision";

    public static final String PARAM_SCALE = "scale";

    public static final String TYPE_BOOLEAN = "boolean";

    public static final String TYPE_CHAR = "char";

    public static final String TYPE_BYTE = "byte";

    public static final String TYPE_SHORT = "short";

    public static final String TYPE_INT = "int";

    public static final String TYPE_LONG = "long";

    public static final String TYPE_FLOAT = "float";

    public static final String TYPE_DOUBLE = "double";

    public static final String TYPE_BIG_DECIMAL = "BigDecimal";

    public static final String TYPE_BIG_INTEGER = "BigInteger";

    public static final String TYPE_DATE = "Date";

    public static final String TYPE_TIME = "Time";

    public static final String TYPE_DATE_TIME = "DateTime";

    public static final String TYPE_ENUM = "Enum";

    public static final String TYPE_IPV4 = "Inet4Address";

    public static final String TYPE_IPV6 = "Inet6Address";

    public static final String TYPE_STRING = "String";

    public static final String TYPE_UUID = "UUID";

    public static final String TYPE_OBJECT = "Object";

    public static final String TYPE_ARRAY = "Array";

    public static final String TYPE_MAP = "Map";

    public static final String TYPE_NESTED = "Nested";

    public static final String TYPE_TUPLE = "Tuple";

    public static final String TYPE_POINT = "Point";

    public static final String TYPE_RING = "Ring";

    public static final String TYPE_POLYGON = "Polygon";

    public static final String TYPE_MULTI_POLYGON = "MultiPolygon";

    public static final String TYPE_CLASS = "Class";

    private static final byte[] HEX_ARRAY = "0123456789ABCDEF".getBytes(StandardCharsets.US_ASCII);

    private static final byte[] UNHEX_PREFIX = "unhex('".getBytes(StandardCharsets.US_ASCII);

    private static final byte[] UNHEX_SUFFIX = "')".getBytes(StandardCharsets.US_ASCII);

    public static BigInteger convertToBigInteger(Inet4Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts IP address to big integer.
     *
     * @param value IP address
     * @return big integer
     */
    public static BigInteger convertToBigInteger(Inet6Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts UUID to big integer.
     *
     * @param value UUID
     * @return big integer
     */
    public static BigInteger convertToBigInteger(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean convertToBoolean(char value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean convertToBoolean(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToHexString(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToUnhexExpression(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Instant convertToInstant(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime convertToDateTime(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZonedDateTime convertToDateTime(BigDecimal value, TimeZone tz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZonedDateTime convertToDateTime(BigDecimal value, ZoneId zone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OffsetDateTime convertToDateTime(BigDecimal value, ZoneOffset offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Inet4Address convertToIpv4(Inet6Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Inet4Address convertToIpv4(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Inet4Address convertToIpv4(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Inet6Address convertToIpv6(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Inet6Address convertToIpv6(Inet4Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Inet6Address convertToIpv6(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "squid:S3776" })
    public static String convertToSqlExpression(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToString(boolean[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToString(char[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToString(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToString(short[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToString(int[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToString(long[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToString(float[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToString(double[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToString(ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UUID convertToUuid(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToQuotedString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T extends Object> T[] createObjectArray(Class<T> clazz, int length, int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object createPrimitiveArray(Class<?> clazz, int length, int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseArrayValue<?> fillByteArray(ClickHouseArrayValue<?> array, ClickHouseDataConfig config, ClickHouseColumn column, ClickHouseInputStream input, ClickHouseDeserializer deserializer, int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object extractSingleValue(Collection<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object extractSingleValue(Enumeration<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object extractSingleValue(Map<?, ?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseValue[] newValues(ClickHouseDataConfig config, List<ClickHouseColumn> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseValue[] newValues(ClickHouseDataConfig config, ClickHouseColumn[] columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ClickHouseValues() {
    }
}
