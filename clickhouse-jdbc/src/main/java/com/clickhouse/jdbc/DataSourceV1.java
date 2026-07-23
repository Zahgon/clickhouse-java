package com.clickhouse.jdbc;

import javax.sql.DataSource;
import com.clickhouse.client.config.ClickHouseDefaults;
import com.clickhouse.jdbc.internal.ClickHouseConnectionImpl;
import com.clickhouse.jdbc.internal.ClickHouseJdbcUrlParser;
import com.clickhouse.jdbc.internal.ClickHouseJdbcUrlParser.ConnectionInfo;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.Properties;
import java.util.logging.Logger;

@Deprecated
public class DataSourceV1 extends JdbcWrapper implements DataSource {

    private final String url;

    private final Properties props;

    protected final DriverV1 driver;

    protected final ConnectionInfo connInfo;

    protected PrintWriter printWriter;

    protected int loginTimeoutSeconds = 0;

    public DataSourceV1(String url) throws SQLException {
        this(url, new Properties());
    }

    public DataSourceV1(String url, Properties properties) throws SQLException {
        if (url == null) {
            throw new IllegalArgumentException("Incorrect ClickHouse jdbc url. It must be not null");
        }
        this.url = url;
        this.props = new Properties();
        if (properties != null && !properties.isEmpty()) {
            this.props.putAll(properties);
        }
        this.driver = new DriverV1();
        this.connInfo = ClickHouseJdbcUrlParser.parse(url, properties);
    }

    @Override
    public ClickHouseConnection getConnection() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseConnection getConnection(String username, String password) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PrintWriter getLogWriter() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLogWriter(PrintWriter out) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLoginTimeout(int seconds) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLoginTimeout() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Logger getParentLogger() throws SQLFeatureNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
