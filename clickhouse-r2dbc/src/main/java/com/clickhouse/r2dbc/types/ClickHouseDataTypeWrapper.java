package com.clickhouse.r2dbc.types;

import com.clickhouse.data.ClickHouseDataType;
import io.r2dbc.spi.Type;

public class ClickHouseDataTypeWrapper implements Type {

    final ClickHouseDataType dType;

    private ClickHouseDataTypeWrapper(ClickHouseDataType dType) {
        this.dType = dType;
    }

    public static ClickHouseDataTypeWrapper of(ClickHouseDataType dType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<?> getJavaType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
