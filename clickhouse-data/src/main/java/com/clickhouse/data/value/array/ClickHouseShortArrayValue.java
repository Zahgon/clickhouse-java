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
import com.clickhouse.data.value.UnsignedShort;

/**
 * Wrapper of {@code short[]}.
 */
@Deprecated
public class ClickHouseShortArrayValue extends ClickHouseObjectValue<short[]> implements ClickHouseArraySequence {

    static final class UnsignedShortArrayValue extends ClickHouseShortArrayValue {

        @Override
        public Object[] asArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String asString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public UnsignedShortArrayValue copy(boolean deep) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public UnsignedShortArrayValue update(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected UnsignedShortArrayValue(short[] value) {
            super(value);
        }
    }

    private static final String TYPE_NAME = "short[]";

    public static ClickHouseShortArrayValue ofEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortArrayValue ofUnsignedEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortArrayValue of(short[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortArrayValue ofUnsigned(short[] value) {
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
    public static ClickHouseShortArrayValue of(ClickHouseValue ref, short[] value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseShortArrayValue(short[] value) {
        super(value);
    }

    @Override
    protected ClickHouseShortArrayValue set(short[] value) {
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
    public ClickHouseShortArrayValue copy(boolean deep) {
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
    public ClickHouseShortArrayValue resetToDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue resetToNullOrEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toSqlExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(boolean[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(char[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(short[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(int[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(long[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(float[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(double[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(Inet4Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(Inet6Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(LocalDate value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(LocalTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(Collection<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(Enumeration<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(Map<?, ?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(Object[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseValue updateUnknown(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortArrayValue update(Object value) {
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
