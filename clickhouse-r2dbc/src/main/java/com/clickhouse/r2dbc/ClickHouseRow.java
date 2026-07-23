package com.clickhouse.r2dbc;

import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseRecord;
import io.r2dbc.spi.Row;
import io.r2dbc.spi.RowMetadata;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ClickHouseRow implements Row {

    final ClickHouseRecord record;

    final ClickHouseRowMetadata rowMetadata;

    ClickHouseRow(ClickHouseRecord record, List<ClickHouseColumn> columnList) {
        this.record = record;
        this.rowMetadata = new ClickHouseRowMetadata(columnList.stream().map(ClickHouseColumnMetadata::new).collect(Collectors.toMap(ClickHouseColumnMetadata::getName, Function.identity(), // since every key will be unique, won't need to merge so just overwrite with the latest one.
        (v1, v2) -> v2, LinkedHashMap::new)));
    }

    @Override
    public RowMetadata getMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T get(int i, Class<T> aClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T get(String name, Class<T> aClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
