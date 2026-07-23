package com.clickhouse.jdbc.types;

import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.jdbc.internal.ExceptionUtils;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.Map;

public class Struct implements java.sql.Struct {

    private final Object[] attributes;

    private final ClickHouseColumn column;

    public Struct(ClickHouseColumn column, Object[] attributes) {
        this.column = column;
        this.attributes = attributes;
    }

    @Override
    public String getSQLTypeName() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] getAttributes() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] getAttributes(Map<String, Class<?>> map) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseColumn getColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
