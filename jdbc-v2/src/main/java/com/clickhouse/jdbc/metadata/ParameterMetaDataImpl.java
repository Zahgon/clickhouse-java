package com.clickhouse.jdbc.metadata;

import com.clickhouse.jdbc.JdbcV2Wrapper;
import java.sql.ParameterMetaData;
import java.sql.SQLException;
import java.sql.Types;

/**
 * Implement ParameterMetaData interface and provides minimal information about parameters.
 * This class will return only actual number of parameters.
 * This class cannot be used to determine exact datatype for a parameter.
 */
public class ParameterMetaDataImpl implements ParameterMetaData, JdbcV2Wrapper {

    private static final int FAIL_SAFE_PRECISION = 0;

    private static final int FAIL_SAFE_SCALE = 0;

    private final int paramCount;

    public ParameterMetaDataImpl(int paramCount) {
        this.paramCount = paramCount;
    }

    @Override
    public int getParameterCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkParamIndex(int index) throws SQLException {
        if (index > paramCount || index < 1) {
            throw new SQLException("Parameter index out of range. " + (paramCount == 0 ? "There are no parameters" : "[1," + paramCount + "]"));
        }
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
