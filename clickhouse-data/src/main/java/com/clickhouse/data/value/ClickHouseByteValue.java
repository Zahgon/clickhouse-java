package com.clickhouse.data.value;

import java.math.BigDecimal;
import java.math.BigInteger;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;

/**
 * Wrapper class of {@code byte}.
 */
@Deprecated
public class ClickHouseByteValue implements ClickHouseValue {

    /**
     * Unsigned version of {@code ClickHouseByteValue}.
     */
    static final class UnsignedByteValue extends ClickHouseByteValue {

        protected UnsignedByteValue(boolean isNull, byte value) {
            super(isNull, value);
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
        public ClickHouseByteValue copy(boolean deep) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toSqlExpression() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseByteValue update(BigInteger value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseByteValue update(BigDecimal value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseByteValue update(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static ClickHouseByteValue ofNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteValue ofUnsignedNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteValue ofNull(boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteValue ofNull(ClickHouseValue ref, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteValue of(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteValue ofUnsigned(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteValue of(byte value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteValue of(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteValue ofUnsigned(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteValue of(int value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteValue of(Number value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteValue of(ClickHouseValue ref, byte value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isNull;

    private byte value;

    protected ClickHouseByteValue(boolean isNull, byte value) {
        set(isNull, value);
    }

    protected final ClickHouseByteValue set(boolean isNull, byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final byte getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue copy(boolean deep) {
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
    public ClickHouseByteValue resetToDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue resetToNullOrEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toSqlExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(char value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteValue update(Object value) {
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
