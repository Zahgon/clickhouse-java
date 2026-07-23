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
import com.clickhouse.data.ClickHouseDataConfig;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;

/**
 * Wrapper class of {@link BigDecimal}.
 */
@Deprecated
public class ClickHouseBigDecimalValue extends ClickHouseObjectValue<BigDecimal> {

    public static ClickHouseBigDecimalValue ofNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBigDecimalValue ofNull(ClickHouseValue ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBigDecimalValue of(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBigDecimalValue of(ClickHouseValue ref, BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseBigDecimalValue(BigDecimal value) {
        super(value);
    }

    @Override
    public ClickHouseBigDecimalValue copy(boolean deep) {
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
    public BigDecimal asBigDecimal() {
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

    public int getScale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue resetToDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toSqlExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(char value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(Inet4Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(Inet6Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(LocalDate value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(LocalTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBigDecimalValue update(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
