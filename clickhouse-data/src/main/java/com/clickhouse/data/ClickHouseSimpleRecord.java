package com.clickhouse.data;

import java.util.Collections;
import java.util.Map;

/**
 * Default implementation of {@link com.clickhouse.data.ClickHouseRecord},
 * which is simply a combination of list of columns and array of values.
 */
@Deprecated
public class ClickHouseSimpleRecord implements ClickHouseRecord {

    public static final ClickHouseSimpleRecord EMPTY = new ClickHouseSimpleRecord(Collections.emptyMap(), new ClickHouseValue[0]);

    private final Map<String, Integer> columnsIndex;

    private ClickHouseValue[] values;

    public static ClickHouseRecord of(Map<String, Integer> columnsIndex, ClickHouseValue[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseSimpleRecord(Map<String, Integer> columnsIndex, ClickHouseValue[] values) {
        this.columnsIndex = columnsIndex;
        this.values = values;
    }

    protected ClickHouseValue[] getValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void update(ClickHouseValue[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void update(Object[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseRecord copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseValue getValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseValue getValue(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
