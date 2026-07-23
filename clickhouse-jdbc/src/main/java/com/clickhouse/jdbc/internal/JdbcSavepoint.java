package com.clickhouse.jdbc.internal;

import java.sql.SQLException;
import java.sql.Savepoint;
import com.clickhouse.jdbc.SqlExceptionUtils;

@Deprecated
public class JdbcSavepoint implements Savepoint {

    final int id;

    final String name;

    JdbcSavepoint(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int getSavepointId() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSavepointName() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
