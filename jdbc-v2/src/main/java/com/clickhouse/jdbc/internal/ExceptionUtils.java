package com.clickhouse.jdbc.internal;

import com.clickhouse.client.api.ClientException;
import com.clickhouse.client.api.ClientMisconfigurationException;
import com.clickhouse.client.api.ConnectionInitiationException;
import com.clickhouse.client.api.ServerException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.net.MalformedURLException;
import java.sql.SQLDataException;
import java.sql.SQLException;

/**
 * Helper class for building {@link SQLException}.
 */
public final class ExceptionUtils {

    private static final Logger log = LoggerFactory.getLogger(ExceptionUtils.class);

    public static final String SQL_STATE_CLIENT_ERROR = "HY000";

    public static final String SQL_STATE_OPERATION_CANCELLED = "HY008";

    public static final String SQL_STATE_CONNECTION_EXCEPTION = "08000";

    public static final String SQL_STATE_SQL_ERROR = "07000";

    public static final String SQL_STATE_NO_DATA = "02000";

    public static final String SQL_STATE_INVALID_SCHEMA = "3F000";

    public static final String SQL_STATE_INVALID_TX_STATE = "25000";

    public static final String SQL_STATE_DATA_EXCEPTION = "22000";

    // Used only when feature is not supported
    public static final String SQL_STATE_FEATURE_NOT_SUPPORTED = "0A000";

    // Used only when method is called on wrong object type (for example, PreparedStatement.addBatch(String))
    public static final String SQL_STATE_WRONG_OBJECT_TYPE = "42809";

    public static final String SQL_STATE_TYPE_MISMATCH = "2200G";

    //Private constructor
    private ExceptionUtils() {
    }

    // https://en.wikipedia.org/wiki/SQLSTATE
    public static SQLException toSqlState(Exception cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SQLException toSqlState(String message, String debugMessage, Exception cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Throwable getRootCause(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
