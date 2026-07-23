package com.clickhouse.data.format;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import com.clickhouse.data.ClickHouseByteBuffer;
import com.clickhouse.data.ClickHouseByteUtils;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.data.ClickHouseValues;
import com.clickhouse.data.value.ClickHouseBitmap;

/**
 * Utility class for dealing with binary stream and data.
 */
@Deprecated
public final class BinaryStreamUtils {

    public static final int U_INT8_MAX = (1 << 8) - 1;

    public static final int U_INT16_MAX = (1 << 16) - 1;

    public static final long U_INT32_MAX = (1L << 32) - 1;

    public static final BigInteger U_INT64_MAX = new BigInteger(1, new byte[] { (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF });

    public static final BigInteger U_INT128_MAX = new BigInteger(1, new byte[] { (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF });

    public static final BigInteger U_INT256_MAX = new BigInteger(1, new byte[] { (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF });

    public static final int DATE32_MAX = (int) LocalDate.of(2299, 12, 31).toEpochDay();

    public static final int DATE32_MIN = (int) LocalDate.of(1900, 1, 1).toEpochDay();

    public static final BigDecimal DECIMAL32_MAX = new BigDecimal("1000000000");

    public static final BigDecimal DECIMAL32_MIN = new BigDecimal("-1000000000");

    public static final BigDecimal DECIMAL64_MAX = new BigDecimal("1000000000000000000");

    public static final BigDecimal DECIMAL64_MIN = new BigDecimal("-1000000000000000000");

    public static final BigDecimal DECIMAL128_MAX = new BigDecimal("100000000000000000000000000000000000000");

    public static final BigDecimal DECIMAL128_MIN = new BigDecimal("-100000000000000000000000000000000000000");

    public static final BigDecimal DECIMAL256_MAX = new BigDecimal("10000000000000000000000000000000000000000000000000000000000000000000000000000");

    public static final BigDecimal DECIMAL256_MIN = new BigDecimal("-10000000000000000000000000000000000000000000000000000000000000000000000000000");

    public static final long DATETIME64_MAX = LocalDateTime.of(LocalDate.of(2299, 12, 31), LocalTime.MAX).toEpochSecond(ZoneOffset.UTC);

    public static final long DATETIME64_9_MAX = LocalDateTime.of(2262, 4, 11, 23, 47, 16, 0).toEpochSecond(ZoneOffset.UTC);

    public static final long DATETIME64_MIN = LocalDateTime.of(LocalDate.of(1900, 1, 1), LocalTime.MIN).toEpochSecond(ZoneOffset.UTC);

    public static final long MILLIS_IN_DAY = TimeUnit.DAYS.toMillis(1);

    public static final long DATETIME_MAX = U_INT32_MAX * 1000L;

    public static final BigDecimal NANOS = new BigDecimal(BigInteger.TEN.pow(9));

    private static final int[] BASES = new int[] { 1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000 };

    private static <T extends Enum<T>> T toEnum(int value, Class<T> enumType) {
        for (T t : ClickHouseChecker.nonNull(enumType, "enumType").getEnumConstants()) {
            if (t.ordinal() == value) {
                return t;
            }
        }
        throw new IllegalArgumentException(ClickHouseUtils.format("Enum [%s] does not contain value [%d]", enumType, value));
    }

    public static int toInt32(ClickHouseByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int toInt32(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long toInt64(ClickHouseByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long toInt64(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setInt32(byte[] bytes, int offset, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setInt64(byte[] bytes, int offset, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] reverse(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getVarIntSize(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getVarLongSize(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("squid:S2095")
    public static void writeByteBuffer(OutputStream output, ByteBuffer buffer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmap readBitmap(ClickHouseInputStream input, ClickHouseDataType dataType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeBitmap(OutputStream output, ClickHouseBitmap bitmap) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeBytes(OutputStream output, byte[] bytes) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static char[] readCharacters(Reader input, int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean readBoolean(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeBoolean(OutputStream output, boolean value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeBoolean(OutputStream output, int value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Enum<T>> T readEnum8(ClickHouseInputStream input, Class<T> enumType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte readEnum8(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeEnum8(OutputStream output, byte value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Enum<T>> void writeEnum8(OutputStream output, T value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Enum<T>> T readEnum16(ClickHouseInputStream input, Class<T> enumType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static short readEnum16(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeEnum16(OutputStream output, int value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Enum<T>> void writeEnum16(OutputStream output, T value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] readGeoPoint(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeGeoPoint(OutputStream output, double[] value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeGeoPoint(OutputStream output, double x, double y) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[][] readGeoRing(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeGeoRing(OutputStream output, double[][] value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[][][] readGeoPolygon(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeGeoPolygon(OutputStream output, double[][][] value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[][][][] readGeoMultiPolygon(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeGeoMultiPolygon(OutputStream output, double[][][][] value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean readNull(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeNull(OutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeNonNull(OutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Inet4Address readInet4Address(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeInet4Address(OutputStream output, Inet4Address value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Inet6Address readInet6Address(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeInet6Address(OutputStream output, Inet6Address value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte readInt8(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeInt8(OutputStream output, byte value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeInt8(OutputStream output, int value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static short readUnsignedInt8(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeUnsignedInt8(OutputStream output, int value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static short readInt16(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeInt16(OutputStream output, short value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeInt16(OutputStream output, int value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readUnsignedInt16(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeUnsignedInt16(OutputStream output, int value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readInt32(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeInt32(OutputStream output, int value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long readUnsignedInt32(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeUnsignedInt32(OutputStream output, long value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long readInt64(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeInt64(OutputStream output, long value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger readUnsignedInt64(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeUnsignedInt64(OutputStream output, long value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeUnsignedInt64(OutputStream output, BigInteger value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger readInt128(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeInt128(OutputStream output, BigInteger value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger readUnsignedInt128(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeUnsignedInt128(OutputStream output, BigInteger value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger readInt256(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeInt256(OutputStream output, BigInteger value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger readUnsignedInt256(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeUnsignedInt256(OutputStream output, BigInteger value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float readFloat32(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeFloat32(OutputStream output, float value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double readFloat64(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeFloat64(OutputStream output, double value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UUID readUuid(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeUuid(OutputStream output, java.util.UUID value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeBigInteger(OutputStream output, BigInteger value, int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal readDecimal(ClickHouseInputStream input, int precision, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDecimal(OutputStream output, BigDecimal value, int precision, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal readDecimal32(ClickHouseInputStream input, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDecimal32(OutputStream output, BigDecimal value, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal readDecimal64(ClickHouseInputStream input, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDecimal64(OutputStream output, BigDecimal value, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal readDecimal128(ClickHouseInputStream input, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDecimal128(OutputStream output, BigDecimal value, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal readDecimal256(ClickHouseInputStream input, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDecimal256(OutputStream output, BigDecimal value, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDate readDate(ClickHouseInputStream input, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDate readDate(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDate(OutputStream output, LocalDate value, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDate(OutputStream output, LocalDate value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDate readDate32(ClickHouseInputStream input, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDate readDate32(ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDate32(OutputStream output, LocalDate value, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDate32(OutputStream output, LocalDate value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime readDateTime(ClickHouseInputStream input, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime readDateTime(ClickHouseInputStream input, int scale, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDateTime(OutputStream output, LocalDateTime value, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDateTime(OutputStream output, LocalDateTime value, int scale, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime readDateTime32(ClickHouseInputStream input, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDateTime32(OutputStream output, LocalDateTime value, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime readDateTime64(ClickHouseInputStream input, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime readDateTime64(ClickHouseInputStream input, int scale, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDateTime64(OutputStream output, LocalDateTime value, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeDateTime64(OutputStream output, LocalDateTime value, int scale, TimeZone tz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String readFixedString(ClickHouseInputStream input, int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String readFixedString(ClickHouseInputStream input, int length, Charset charset) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeFixedString(OutputStream output, String value, int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeFixedString(OutputStream output, String value, int length, Charset charset) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String readString(Reader input, int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeString(OutputStream output, String value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeString(OutputStream output, String value, Charset charset) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeString(OutputStream output, byte[] value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readVarInt(InputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readVarInt(ByteBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeVarInt(OutputStream output, long value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeVarInt(ByteBuffer buffer, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BinaryStreamUtils() {
    }
}
