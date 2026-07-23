package com.clickhouse.client.api;

import com.clickhouse.client.api.data_formats.internal.BinaryStreamReader;
import com.clickhouse.data.ClickHouseDataType;
import java.math.BigInteger;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import static com.clickhouse.client.api.data_formats.internal.BinaryStreamReader.BASES;

public class DataTypeUtils {

    /**
     * Formatter for the DateTime type.
     */
    public static DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss");

    /**
     * Formatter for the Date type.
     */
    public static DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("uuuu-MM-dd");

    /**
     * Formatter for the DateTime type with nanoseconds.
     */
    public static DateTimeFormatter DATETIME_WITH_NANOS_FORMATTER = new DateTimeFormatterBuilder().appendPattern("uuuu-MM-dd HH:mm:ss").appendFraction(ChronoField.NANO_OF_SECOND, 0, 9, true).toFormatter();

    private static final DateTimeFormatter INSTANT_FORMATTER = new DateTimeFormatterBuilder().appendValue(ChronoField.INSTANT_SECONDS).appendFraction(ChronoField.NANO_OF_SECOND, 9, 9, true).toFormatter();

    public static final DateTimeFormatter TIME_WITH_NANOS_FORMATTER = new DateTimeFormatterBuilder().appendPattern("HH:mm:ss").appendFraction(ChronoField.NANO_OF_SECOND, 0, 9, true).toFormatter();

    public static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static final DateTimeFormatter DATE_TIME_WITH_OPTIONAL_NANOS = new DateTimeFormatterBuilder().appendPattern("uuuu-MM-dd HH:mm:ss").appendOptional(new DateTimeFormatterBuilder().appendFraction(ChronoField.NANO_OF_SECOND, 0, 9, true).toFormatter()).toFormatter();

    public static String formatInstant(Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatInstant(Instant instant, ClickHouseDataType dataTypeHint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatInstant(Instant instant, ClickHouseDataType dataTypeHint, ZoneId timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String formatInstantDefault(Instant instant) {
        return INSTANT_FORMATTER.format(instant);
    }

    public static Instant instantFromTime64Integer(int precision, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime localTimeFromTime64Integer(int precision, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String durationToTimeString(Duration duration, int precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Duration localDateTimeToDuration(LocalDateTime localDateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDate toLocalDate(Date sqlDate, TimeZone timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime toLocalTime(Time sqlTime, TimeZone timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime toLocalDateTime(Timestamp sqlTimestamp, TimeZone timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZonedDateTime toZonedDateTime(Timestamp sqlTimestamp, TimeZone timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ==================== LocalDate/LocalTime/LocalDateTime to SQL types ====================
    public static Date toSqlDate(LocalDate localDate, TimeZone timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Time toSqlTime(LocalTime localTime, TimeZone timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Timestamp toSqlTimestamp(LocalDateTime localDateTime, TimeZone timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final BigInteger NANOS_IN_SECOND = BigInteger.valueOf(1_000_000_000L);

    // Max value of epoch second that can be converted to nanosecond without overflow (and fine to add Integer.MAX nanoseconds)
    // Used to avoid BigInteger on small numbers
    private static final long MAX_EPOCH_SECONDS_WITHOUT_OVERFLOW = (Long.MAX_VALUE - Integer.MAX_VALUE) / 1_000_000_000L;

    public static String toUnixTimestampString(long seconds, int nanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toUnixTimestampString(LocalDateTime localTs, TimeZone localTz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toUnixTimestampString(Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
