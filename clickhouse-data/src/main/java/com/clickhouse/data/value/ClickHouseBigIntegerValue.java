package com.clickhouse.data.value;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.UUID;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;

/**
 * Wrapper class of {@link BigInteger}.
 */
@Deprecated
public class ClickHouseBigIntegerValue extends ClickHouseObjectValue<BigInteger> {

    public static ClickHouseBigIntegerValue ofNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBigIntegerValue ofNull(ClickHouseValue ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBigIntegerValue of(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBigIntegerValue of(ClickHouseValue ref, BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseBigIntegerValue(BigInteger value) {
        super(value);
    }

    @Override
    public ClickHouseBigIntegerValue copy(boolean deep) {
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
    public ClickHouseBigIntegerValue resetToDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toSqlExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(char value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(Inet4Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(Inet6Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(LocalDate value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(LocalTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigIntegerValue update(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
