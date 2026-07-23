package com.clickhouse.data.value.array;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import com.clickhouse.data.ClickHouseArraySequence;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;
import com.clickhouse.data.value.ClickHouseObjectValue;
import com.clickhouse.data.value.UnsignedLong;

/**
 * Wrapper of {@code long[]}.
 */
@Deprecated
public class ClickHouseLongArrayValue extends ClickHouseObjectValue<long[]> implements ClickHouseArraySequence {

    static final class UnsignedLongArrayValue extends ClickHouseLongArrayValue {

        @Override
        public Object[] asArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String asString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public UnsignedLongArrayValue copy(boolean deep) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public UnsignedLongArrayValue update(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected UnsignedLongArrayValue(long[] value) {
            super(value);
        }
    }

    private static final String TYPE_NAME = "long[]";

    public static ClickHouseLongArrayValue ofEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongArrayValue ofUnsignedEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongArrayValue of(long[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongArrayValue ofUnsigned(long[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Update value of the given object or create a new instance if {@code ref} is
     * null.
     *
     * @param ref      object to update, could be null
     * @param value    value
     * @param unsigned true if {@code value} is unsigned; false otherwise
     * @return same object as {@code ref} or a new instance if it's null
     */
    public static ClickHouseLongArrayValue of(ClickHouseValue ref, long[] value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseLongArrayValue(long[] value) {
        super(value);
    }

    @Override
    protected ClickHouseLongArrayValue set(long[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] asArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <E> E[] asArray(Class<E> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> Map<K, V> asMap(Class<K> keyClass, Class<V> valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String asString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue copy(boolean deep) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNullable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNullOrEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue resetToDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue resetToNullOrEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toSqlExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(boolean[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(char[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(short[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(int[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(long[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(float[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(double[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(Inet4Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(Inet6Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(LocalDate value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(LocalTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(Collection<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(Enumeration<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(Map<?, ?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(Object[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseValue updateUnknown(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongArrayValue update(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseArraySequence allocate(int length, Class<?> clazz, int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <V extends ClickHouseValue> V getValue(int index, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseArraySequence setValue(int index, ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
