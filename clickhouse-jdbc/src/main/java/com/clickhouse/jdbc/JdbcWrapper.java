package com.clickhouse.jdbc;

import java.sql.SQLException;

@Deprecated
public abstract class JdbcWrapper {

    public <T> T unwrap(Class<T> iface) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWrapperFor(Class<?> iface) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
