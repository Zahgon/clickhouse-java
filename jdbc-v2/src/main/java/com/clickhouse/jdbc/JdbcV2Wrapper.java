package com.clickhouse.jdbc;

import java.sql.SQLException;
import java.sql.Wrapper;

public interface JdbcV2Wrapper extends Wrapper {

    default boolean isWrapperFor(Class<?> iface) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default <T> T unwrap(Class<T> iface) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
