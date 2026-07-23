package com.clickhouse.data;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Wrapper of a value returned from ClickHouse. It could be as simple as one
 * single byte or in a complex structure like nested arrays. It also provides
 * convenient methods for type conversion(e.g. use {@link #asDateTime()} to
 * convert an integer to {@link java.time.LocalDateTime}).
 */
public interface ClickHouseValue extends Serializable {

    default UnsupportedOperationException newUnsupportedException(String from, String to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a copy of this value object.
     *
     * @param deep true to create a deep copy; false for a shallow copy
     * @return copy of this value object
     */
    ClickHouseValue copy(boolean deep);

    default boolean isInfinity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isNaN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isNullable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the value is null, or empty for non-null types like Array, Tuple
     * and Map.
     *
     * <p>
     * Please pay attention that only nullability will be considered for String,
     * meaning this method will return {@code false} for an empty string. This is
     * because String is treated as value-based type instead of a container like
     * Array.
     *
     * @return true if the value is null or empty; false otherwise
     */
    boolean isNullOrEmpty();

    default Object[] asArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default <T> T[] asArray(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default InputStream asByteStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Reader asCharacterStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean asBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default char asCharacter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets value as byte.
     *
     * @return byte value
     */
    byte asByte();

    /**
     * Gets value as short.
     *
     * @return short value
     */
    short asShort();

    /**
     * Gets value as integer.
     *
     * @return integer value
     */
    int asInteger();

    /**
     * Gets value as long.
     *
     * @return long value
     */
    long asLong();

    /**
     * Gets value as {@link java.math.BigInteger}.
     *
     * @return big integer, could be null
     */
    BigInteger asBigInteger();

    /**
     * Gets value as float.
     *
     * @return float value
     */
    float asFloat();

    /**
     * Gets value as double.
     *
     * @return double value
     */
    double asDouble();

    default BigDecimal asBigDecimal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets value as {@link java.math.BigDecimal}.
     *
     * @param scale scale of the decimal
     * @return big decimal, could be null
     */
    BigDecimal asBigDecimal(int scale);

    default LocalDate asDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default LocalTime asTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default LocalTime asTime(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default LocalDateTime asDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Instant asInstant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OffsetDateTime asOffsetDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ZonedDateTime asZonedDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default LocalDateTime asDateTime(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Instant asInstant(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default OffsetDateTime asOffsetDateTime(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ZonedDateTime asZonedDateTime(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T extends Enum<T>> T asEnum(Class<T> enumType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Inet4Address asInet4Address() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Inet6Address asInet6Address() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Map<Object, Object> asMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <K, V> Map<K, V> asMap(Class<K> keyClass, Class<V> valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets value as an object.
     *
     * @return an object representing the value, could be null
     */
    Object asObject();

    default Object asRawObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T, E extends Enum<E>> T asObject(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default byte[] asBinary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default byte[] asBinary(int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default byte[] asBinary(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default byte[] asBinary(int length, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String asString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<Object> asTuple() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default UUID asUuid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resets to default value of corresponding data type.
     *
     * @return this object
     */
    ClickHouseValue resetToDefault();

    /**
     * Resets value to null, or empty when null is not supported(e.g. Array, Tuple
     * and Map etc.).
     *
     * <p>
     * Keep in mind that String is value-based type, so this method will change its
     * value to null instead of an empty string.
     *
     * @return this object
     */
    ClickHouseValue resetToNullOrEmpty();

    /**
     * Converts the value to escaped SQL expression. For example, number 123 will be
     * converted to {@code 123}, while string "12'3" will be converted to @{code
     * '12\'3'}.
     *
     * @return escaped SQL expression
     */
    String toSqlExpression();

    default ClickHouseValue update(InputStream value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(Reader value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(boolean[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(char value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(char[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates value.
     *
     * @param value value to update
     * @return this object
     */
    ClickHouseValue update(byte value);

    default ClickHouseValue update(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates value.
     *
     * @param value value to update
     * @return this object
     */
    ClickHouseValue update(short value);

    default ClickHouseValue update(short[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates value.
     *
     * @param value value to update
     * @return this object
     */
    ClickHouseValue update(int value);

    default ClickHouseValue update(int[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates value.
     *
     * @param value value to update
     * @return this object
     */
    ClickHouseValue update(long value);

    default ClickHouseValue update(long[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates value.
     *
     * @param value value to update
     * @return this object
     */
    ClickHouseValue update(float value);

    default ClickHouseValue update(float[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates value.
     *
     * @param value value to update
     * @return this object
     */
    ClickHouseValue update(double value);

    default ClickHouseValue update(double[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates value.
     *
     * @param value value to update
     * @return this object
     */
    ClickHouseValue update(BigInteger value);

    /**
     * Updates value.
     *
     * @param value value to update
     * @return this object
     */
    ClickHouseValue update(BigDecimal value);

    default ClickHouseValue update(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(Inet4Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(Inet6Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(LocalDate value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(LocalTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(Instant value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(OffsetDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(ZonedDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(Collection<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(Enumeration<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue update(Map<?, ?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates value.
     *
     * @param value value to update
     * @return this object
     */
    ClickHouseValue update(String value);

    default ClickHouseValue update(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates value.
     *
     * @param value value to update
     * @return this object
     */
    ClickHouseValue update(ClickHouseValue value);

    default ClickHouseValue update(Object[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseValue updateUnknown(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("squid:S3776")
    default ClickHouseValue update(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
