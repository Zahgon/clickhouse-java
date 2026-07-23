package com.clickhouse.r2dbc;

import io.r2dbc.spi.ColumnMetadata;
import io.r2dbc.spi.RowMetadata;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

public class ClickHouseRowMetadata implements RowMetadata {

    LinkedHashMap<String, ClickHouseColumnMetadata> columnNameMetadataMap;

    ClickHouseRowMetadata(LinkedHashMap<String, ClickHouseColumnMetadata> columnNameMetadataMap) {
        this.columnNameMetadataMap = columnNameMetadataMap;
    }

    @Override
    public ColumnMetadata getColumnMetadata(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ColumnMetadata getColumnMetadata(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<? extends ColumnMetadata> getColumnMetadatas() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // deprecated method
    public Collection<String> getColumnNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
