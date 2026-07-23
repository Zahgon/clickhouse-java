package com.clickhouse.data.value;

import java.math.BigDecimal;
import java.math.BigInteger;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;

/**
 * Wrapper class of {@code int}.
 */
@Deprecated
public class ClickHouseIntegerValue implements ClickHouseValue {

    /**
     * Unsigned version of {@code ClickHouseIntegerValue}.
     */
    static final class UnsignedIntegerValue extends ClickHouseIntegerValue {

        protected UnsignedIntegerValue(boolean isNull, int value) {
            super(isNull, value);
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
        public ClickHouseIntegerValue copy(boolean deep) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toSqlExpression() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseIntegerValue update(byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseIntegerValue update(short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseIntegerValue update(BigInteger value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseIntegerValue update(BigDecimal value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseIntegerValue update(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static ClickHouseIntegerValue ofNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseIntegerValue ofUnsignedNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseIntegerValue ofNull(boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseIntegerValue ofNull(ClickHouseValue ref, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseIntegerValue of(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseIntegerValue ofUnsigned(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseIntegerValue of(int value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseIntegerValue of(Number value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseIntegerValue of(ClickHouseValue ref, int value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isNull;

    private int value;

    protected ClickHouseIntegerValue(boolean isNull, int value) {
        set(isNull, value);
    }

    protected final ClickHouseIntegerValue set(boolean isNull, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue copy(boolean deep) {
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
    public ClickHouseIntegerValue resetToDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue resetToNullOrEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toSqlExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(char value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseIntegerValue update(Object value) {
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
