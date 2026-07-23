package com.clickhouse.data.value;

import java.math.BigDecimal;
import java.math.BigInteger;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;

/**
 * Wrapper class of {@code long}.
 */
@Deprecated
public class ClickHouseLongValue implements ClickHouseValue {

    /**
     * Unsigned version of {@code ClickHouseLongValue}.
     */
    static final class UnsignedLongValue extends ClickHouseLongValue {

        protected UnsignedLongValue(boolean isNull, long value) {
            super(isNull, value);
        }

        @Override
        public BigInteger asBigInteger() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public float asFloat() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public double asDouble() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BigDecimal asBigDecimal(int scale) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object asObject() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String asString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseLongValue copy(boolean deep) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toSqlExpression() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseLongValue update(byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseLongValue update(short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseLongValue update(int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseLongValue update(BigInteger value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseLongValue update(BigDecimal value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseLongValue update(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static ClickHouseLongValue ofNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongValue ofUnsignedNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongValue ofNull(boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongValue ofNull(ClickHouseValue ref, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongValue of(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongValue ofUnsigned(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongValue of(long value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongValue of(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongValue ofUnsigned(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongValue of(int value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongValue of(Number value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseLongValue of(ClickHouseValue ref, long value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isNull;

    private long value;

    protected ClickHouseLongValue(boolean isNull, long value) {
        set(isNull, value);
    }

    protected final ClickHouseLongValue set(boolean isNull, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final long getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue copy(boolean deep) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean isNullOrEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte asByte() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short asShort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int asInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long asLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger asBigInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float asFloat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double asDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigDecimal asBigDecimal(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object asObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String asString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue resetToDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue resetToNullOrEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toSqlExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(char value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseLongValue update(Object value) {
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
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
