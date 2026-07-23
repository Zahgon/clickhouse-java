package com.clickhouse.data.value;

import java.math.BigDecimal;
import java.math.BigInteger;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;

/**
 * Wrapper class of {@code short}.
 */
@Deprecated
public class ClickHouseShortValue implements ClickHouseValue {

    /**
     * Unsigned version of {@code ClickHouseShortValue}.
     */
    static final class UnsignedShortValue extends ClickHouseShortValue {

        protected UnsignedShortValue(boolean isNull, short value) {
            super(isNull, value);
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
        public ClickHouseShortValue copy(boolean deep) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toSqlExpression() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseShortValue update(byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseShortValue update(BigInteger value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseShortValue update(BigDecimal value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseShortValue update(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static ClickHouseShortValue ofNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortValue ofUnsignedNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortValue ofNull(boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortValue ofNull(ClickHouseValue ref, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortValue of(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortValue ofUnsigned(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortValue of(short value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortValue of(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortValue ofUnsigned(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortValue of(int value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortValue of(Number value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseShortValue of(ClickHouseValue ref, short value, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isNull;

    private short value;

    protected ClickHouseShortValue(boolean isNull, short value) {
        set(isNull, value);
    }

    protected final ClickHouseShortValue set(boolean isNull, short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final short getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue copy(boolean deep) {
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
    public ClickHouseShortValue resetToDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue resetToNullOrEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toSqlExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(char value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseShortValue update(Object value) {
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
