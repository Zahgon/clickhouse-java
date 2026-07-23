package com.clickhouse.r2dbc;

import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.r2dbc.types.ClickHouseDataTypeWrapper;
import io.r2dbc.spi.ColumnMetadata;
import io.r2dbc.spi.Type;

public class ClickHouseColumnMetadata implements ColumnMetadata {

    final Type type;

    final String name;

    ClickHouseColumnMetadata(ClickHouseColumn col) {
        // TODO :check alias handling.
        this.name = col.getColumnName();
        this.type = ClickHouseDataTypeWrapper.of(col.getDataType());
    }

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
