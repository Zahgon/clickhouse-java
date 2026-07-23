package com.clickhouse.client.api.internal;

import com.clickhouse.client.api.ClickHouseException;
import com.clickhouse.client.api.DataTypeUtils;
import com.clickhouse.client.api.data_formats.internal.BinaryStreamReader;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataType;
import java.io.IOException;
import java.net.InetAddress;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Date;
import java.util.List;

/**
 * Class designed to convert different data types to Java objects.
 * First use-case is to convert ClickHouse data types to String representation.
 * Note: class is not thread-safe to avoid extra object creation.
 */
public class DataTypeConverter {

    private static final char QUOTE = '\'';

    private static final String NULL = "NULL";

    public static final DataTypeConverter INSTANCE = new DataTypeConverter();

    private final ListAsStringWriter listAsStringWriter = new ListAsStringWriter();

    private final ArrayAsStringWriter arrayAsStringWriter = new ArrayAsStringWriter();

    public String convertToString(Object value, ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String stringToString(Object bytesOrString, ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZoneId UTC_ZONE_ID = ZoneId.of("UTC");

    public static final ZonedDateTime EPOCH_START_OF_THE_DAY = ZonedDateTime.ofInstant(Instant.EPOCH, UTC_ZONE_ID);

    public static final LocalDate EPOCH_DATE = LocalDate.of(1970, 1, 1);

    public String dateToString(Object value, ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String timeToString(Object value, ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String dateTimeToString(Object value, ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String enumToString(Object value, ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String ipvToString(Object value, ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String arrayToString(Object value, ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String arrayToString(Object value, String columnDef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String variantOrDynamicToString(Object value, ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void appendEnquotedArrayElement(String value, ClickHouseColumn elementColumn, Appendable appendable) {
        try {
            if (elementColumn != null && elementColumn.getDataType() == ClickHouseDataType.String) {
                appendable.append(QUOTE).append(value).append(QUOTE);
            } else {
                appendable.append(value);
            }
        } catch (IOException e) {
            throw new ClickHouseException(e.getMessage(), e);
        }
    }

    private final class ArrayAsStringWriter extends BaseCollectionConverter.BaseArrayWriter {

        private ClickHouseColumn column;

        ArrayAsStringWriter() {
            super();
        }

        public void setColumn(ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void onItem(Object item, ListConversionState<Object> state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String convertAndReset(Object list, Appendable acc, ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private final class ListAsStringWriter extends BaseCollectionConverter.BaseListWriter {

        private ClickHouseColumn column;

        public void setColumn(ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void onItem(Object item, ListConversionState<List<?>> state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String convertAndReset(List<?> list, Appendable acc, ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
