package com.clickhouse.jdbc;

import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import com.clickhouse.client.ClickHouseResponse;

@Deprecated
public class ClickHouseScrollableResultSet extends ClickHouseResultSet {

    private final List<byte[]> records;

    public ClickHouseScrollableResultSet(String database, String table, ClickHouseStatement statement, ClickHouseResponse response) throws SQLException {
        super(database, table, statement, response);
        this.records = new LinkedList<>();
    }

    @Override
    public int getType() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeFirst() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterLast() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean first() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean last() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean absolute(int row) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean relative(int rows) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean previous() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
