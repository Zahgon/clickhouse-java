package com.clickhouse.jdbc;

import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseUtils;

@Deprecated
public class ClickHouseResultSetMetaData extends JdbcWrapper implements ResultSetMetaData {

    public static ResultSetMetaData of(JdbcConfig config, String database, String table, List<ClickHouseColumn> columns, JdbcTypeMapping mapper, Map<String, Class<?>> typeMap) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final JdbcConfig config;

    private final String database;

    private final String table;

    private final List<ClickHouseColumn> columns;

    private final JdbcTypeMapping mapper;

    private final Map<String, Class<?>> typeMap;

    protected ClickHouseResultSetMetaData(JdbcConfig config, String database, String table, List<ClickHouseColumn> columns, JdbcTypeMapping mapper, Map<String, Class<?>> typeMap) {
        this.config = config;
        this.database = database;
        this.table = table;
        this.columns = columns;
        this.mapper = mapper;
        this.typeMap = typeMap;
    }

    protected List<ClickHouseColumn> getColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseColumn getColumn(int index) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getColumnCount() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAutoIncrement(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCaseSensitive(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSearchable(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCurrency(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int isNullable(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSigned(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getColumnDisplaySize(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getColumnLabel(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getColumnName(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSchemaName(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPrecision(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getScale(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTableName(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCatalogName(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getColumnType(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getColumnTypeName(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReadOnly(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isWritable(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDefinitelyWritable(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getColumnClassName(int column) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
