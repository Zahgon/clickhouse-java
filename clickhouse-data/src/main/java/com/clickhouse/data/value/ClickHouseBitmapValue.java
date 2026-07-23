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
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;

/**
 * Wrapper class of {@code Bitmap}.
 */
@Deprecated
public class ClickHouseBitmapValue extends ClickHouseObjectValue<ClickHouseBitmap> {

    public static ClickHouseBitmapValue ofEmpty(ClickHouseDataType valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmapValue ofEmpty(ClickHouseValue ref, ClickHouseDataType valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmapValue of(ClickHouseBitmap value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmapValue of(ClickHouseValue ref, ClickHouseBitmap value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseBitmapValue(ClickHouseBitmap value) {
        super(value);
    }

    @Override
    public ClickHouseBitmapValue copy(boolean deep) {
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

    public long getCardinality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue resetToDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toSqlExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(char value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(Inet4Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(Inet6Address value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(LocalDate value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(LocalTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmapValue update(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
