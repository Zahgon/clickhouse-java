package com.clickhouse.data.value;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.TimeZone;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseDataConfig;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;

/**
 * Wrapper class of {@link OffsetDateTime}.
 */
@Deprecated
public class ClickHouseOffsetDateTimeValue extends ClickHouseObjectValue<OffsetDateTime> {

    /**
     * Default value.
     */
    public static final OffsetDateTime DEFAULT = ClickHouseInstantValue.DEFAULT.atOffset(ZoneOffset.UTC);

    public static ClickHouseOffsetDateTimeValue ofNull(int scale, TimeZone tz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseOffsetDateTimeValue ofNull(ClickHouseValue ref, int scale, TimeZone tz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseOffsetDateTimeValue of(LocalDateTime value, int scale, TimeZone tz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseOffsetDateTimeValue of(ClickHouseValue ref, LocalDateTime value, int scale, TimeZone tz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final int scale;

    private final TimeZone tz;

    private final OffsetDateTime defaultValue;

    protected ClickHouseOffsetDateTimeValue(OffsetDateTime value, int scale, TimeZone tz) {
        super(value);
        this.scale = ClickHouseChecker.between(scale, ClickHouseValues.PARAM_SCALE, 0, 9);
        if (tz == null || tz.equals(ClickHouseValues.UTC_TIMEZONE)) {
            this.tz = ClickHouseValues.UTC_TIMEZONE;
            this.defaultValue = DEFAULT;
        } else {
            this.tz = tz;
            this.defaultValue = ClickHouseInstantValue.DEFAULT.atOffset(this.tz.toZoneId().getRules().getOffset(ClickHouseInstantValue.DEFAULT));
        }
    }

    public int getScale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue copy(boolean deep) {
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
    public float asFloat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double asDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger asBigInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigDecimal asBigDecimal(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDate asDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalTime asTime(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDateTime asDateTime(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant asInstant(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OffsetDateTime asOffsetDateTime(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ZonedDateTime asZonedDateTime(int scale) {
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
    public ClickHouseOffsetDateTimeValue resetToDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toSqlExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(Enum<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(LocalDate value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(LocalTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(Instant value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(OffsetDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(ZonedDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(ClickHouseValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOffsetDateTimeValue update(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
