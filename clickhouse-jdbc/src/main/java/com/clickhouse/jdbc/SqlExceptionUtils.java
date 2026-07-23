package com.clickhouse.jdbc;

import java.net.ConnectException;
import java.sql.BatchUpdateException;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import com.clickhouse.client.ClickHouseException;

/**
 * Helper class for building {@link SQLException}.
 */
@Deprecated
public final class SqlExceptionUtils {

    public static final String SQL_STATE_CLIENT_ERROR = "HY000";

    public static final String SQL_STATE_OPERATION_CANCELLED = "HY008";

    public static final String SQL_STATE_CONNECTION_EXCEPTION = "08000";

    public static final String SQL_STATE_SQL_ERROR = "07000";

    public static final String SQL_STATE_NO_DATA = "02000";

    public static final String SQL_STATE_INVALID_SCHEMA = "3F000";

    public static final String SQL_STATE_INVALID_TX_STATE = "25000";

    public static final String SQL_STATE_DATA_EXCEPTION = "22000";

    public static final String SQL_STATE_FEATURE_NOT_SUPPORTED = "0A000";

    private SqlExceptionUtils() {
    }

    private static SQLException create(Throwable e) {
        if (e == null) {
            return unknownError();
        } else if (e instanceof ClickHouseException) {
            return handle((ClickHouseException) e);
        } else if (e instanceof SQLException) {
            return (SQLException) e;
        }
        Throwable cause = e.getCause();
        if (cause instanceof ClickHouseException) {
            return handle((ClickHouseException) cause);
        } else if (cause instanceof SQLException) {
            return (SQLException) cause;
        } else if (cause == null) {
            cause = e;
        }
        return new SQLException(cause);
    }

    // https://en.wikipedia.org/wiki/SQLSTATE
    private static String toSqlState(ClickHouseException e) {
        final String sqlState;
        switch(e.getErrorCode()) {
            case ClickHouseException.ERROR_ABORTED:
            case ClickHouseException.ERROR_CANCELLED:
                sqlState = SQL_STATE_OPERATION_CANCELLED;
                break;
            case ClickHouseException.ERROR_NETWORK:
            case ClickHouseException.ERROR_POCO:
                sqlState = SQL_STATE_CONNECTION_EXCEPTION;
                break;
            case 0:
                sqlState = e.getCause() instanceof ConnectException ? SQL_STATE_CONNECTION_EXCEPTION : SQL_STATE_CLIENT_ERROR;
                break;
            default:
                sqlState = e.getCause() instanceof ConnectException ? SQL_STATE_CONNECTION_EXCEPTION : SQL_STATE_SQL_ERROR;
                break;
        }
        return sqlState;
    }

    public static SQLException clientError(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SQLException clientError(Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SQLException clientError(String message, Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SQLException handle(ClickHouseException e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SQLException handle(Throwable e, Throwable... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BatchUpdateException batchUpdateError(Throwable e, long[] updateCounts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BatchUpdateException queryInBatchError(int[] updateCounts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BatchUpdateException queryInBatchError(long[] updateCounts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SQLException undeterminedExecutionError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SQLException forCancellation(Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SQLFeatureNotSupportedException unsupportedError(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SQLException unknownError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
