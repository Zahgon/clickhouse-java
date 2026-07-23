package com.clickhouse.jdbc.internal;

import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;

public class FeatureManager {

    private final JdbcConfiguration configuration;

    public FeatureManager(JdbcConfiguration configuration) {
        this.configuration = configuration;
    }

    public void unsupportedFeatureThrow(String featureName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unsupportedFeatureThrow(String methodName, boolean doCheck) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
