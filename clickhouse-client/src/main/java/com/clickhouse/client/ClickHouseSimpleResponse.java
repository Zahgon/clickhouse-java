package com.clickhouse.client;

import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.ClickHouseRecordMapper;
import com.clickhouse.data.ClickHouseRecordTransformer;
import com.clickhouse.data.ClickHouseSimpleRecord;
import com.clickhouse.data.ClickHouseValue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * A simple response built on top of two lists: columns and records.
 */
@Deprecated
public class ClickHouseSimpleResponse implements ClickHouseResponse {

    private static final long serialVersionUID = 6883452584393840649L;

    private final TimeZone timeZone;

    public static ClickHouseResponse of(ClickHouseConfig config, List<ClickHouseColumn> columns, Object[][] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseResponse of(ClickHouseConfig config, List<ClickHouseColumn> columns, Object[][] values, ClickHouseResponseSummary summary, TimeZone timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseResponse of(ClickHouseResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseResponse of(ClickHouseResponse response, ClickHouseRecordTransformer func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final List<ClickHouseColumn> columns;

    // better to use simple ClickHouseRecord as template along with raw values
    private final List<ClickHouseRecord> records;

    private final ClickHouseResponseSummary summary;

    private volatile boolean closed;

    protected ClickHouseSimpleResponse(List<ClickHouseColumn> columns, List<ClickHouseRecord> records, ClickHouseResponseSummary summary, TimeZone timeZone) {
        this.columns = columns;
        this.records = Collections.unmodifiableList(records);
        this.summary = summary != null ? summary : ClickHouseResponseSummary.EMPTY;
        this.timeZone = timeZone;
    }

    protected ClickHouseSimpleResponse(List<ClickHouseColumn> columns, ClickHouseValue[][] values, ClickHouseResponseSummary summary, TimeZone timeZone) {
        this.columns = columns;
        Map<String, Integer> columnIndex = IntStream.range(0, columns.size()).boxed().collect(Collectors.toMap(i -> columns.get(i).getColumnName(), i -> i));
        int len = values.length;
        List<ClickHouseRecord> list = new ArrayList<>(len);
        for (int i = 0; i < len; i++) {
            list.add(ClickHouseSimpleRecord.of(columnIndex, values[i]));
        }
        this.records = Collections.unmodifiableList(list);
        this.summary = summary != null ? summary : ClickHouseResponseSummary.EMPTY;
        this.timeZone = timeZone;
    }

    @Override
    public List<ClickHouseColumn> getColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseResponseSummary getSummary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseInputStream getInputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TimeZone getTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<ClickHouseRecord> records() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> Iterable<T> records(Class<T> objClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
