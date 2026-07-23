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
 * Wrapper class of {@link UUID}.
 */
@Deprecated
public class ClickHouseUuidValue extends ClickHouseObjectValue<UUID> {

    /**
     * Default value.
     */
    public static final UUID DEFAULT = new UUID(0L, 0L);

    public static ClickHouseUuidValue ofNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseUuidValue ofNull(ClickHouseValue ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseUuidValue of(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseUuidValue of(ClickHouseValue ref, UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseUuidValue(UUID value) {
        super(value);
    }

    @Override
    public ClickHouseUuidValue copy(boolean deep) {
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
    public UUID asUuid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue resetToDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toSqlExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(Inet4Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(Inet6Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(LocalDate value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(LocalTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseUuidValue update(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
