package com.clickhouse.client.api.metadata;

import com.clickhouse.data.ClickHouseColumn;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class TableSchema {

    private final String tableName;

    private final String query;

    private final String databaseName;

    private final List<ClickHouseColumn> columns;

    private final Map<String, Integer> colIndex;

    private boolean hasDefaults = false;

    public TableSchema(Collection<ClickHouseColumn> columns) {
        this("", "", "", columns);
    }

    public TableSchema(String tableName, String query, String databaseName, Collection<ClickHouseColumn> columns) {
        this.tableName = tableName;
        this.databaseName = databaseName;
        this.query = query;
        this.columns = ImmutableList.copyOf(columns);
        ImmutableMap.Builder<String, Integer> colIndexMapBuilder = ImmutableMap.builder();
        for (int i = 0; i < this.columns.size(); i++) {
            ClickHouseColumn column = this.columns.get(i);
            if (column.hasDefault()) {
                this.hasDefaults = true;
            }
            colIndexMapBuilder.put(this.columns.get(i).getColumnName(), i);
        }
        this.colIndex = colIndexMapBuilder.buildKeepingLast();
    }

    public List<ClickHouseColumn> getColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasDefaults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseColumn getColumnByName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseColumn getColumnByIndex(int colIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String indexToName(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String columnIndexToName(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int nameToColumnIndex(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int nameToIndex(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int findColumnIndex(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String findColumnName(int colIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
