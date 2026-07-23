package com.clickhouse.jdbc.internal;

import java.sql.ParameterMetaData;
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;
import java.util.Map;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.jdbc.JdbcTypeMapping;
import com.clickhouse.jdbc.SqlExceptionUtils;
import com.clickhouse.jdbc.JdbcWrapper;

@Deprecated
public class ClickHouseParameterMetaData extends JdbcWrapper implements ParameterMetaData {

    protected final List<ClickHouseColumn> params;

    protected final JdbcTypeMapping mapper;

    protected final Map<String, Class<?>> typeMap;

    protected ClickHouseParameterMetaData(List<ClickHouseColumn> params, JdbcTypeMapping mapper, Map<String, Class<?>> typeMap) {
        this.params = ClickHouseChecker.nonNull(params, "Parameters");
        this.mapper = mapper;
        this.typeMap = typeMap;
    }

    protected ClickHouseColumn getParameter(int param) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getParameterCount() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int isNullable(int param) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSigned(int param) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPrecision(int param) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getScale(int param) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getParameterType(int param) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getParameterTypeName(int param) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getParameterClassName(int param) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getParameterMode(int param) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
