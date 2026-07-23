package com.clickhouse.jdbc;

import com.clickhouse.jdbc.internal.ExceptionUtils;
import javax.sql.DataSource;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.Properties;
import java.util.logging.Logger;

public class DataSourceImpl implements DataSource, JdbcV2Wrapper {

    private static final Logger log = Logger.getLogger(DataSourceImpl.class.getName());

    private String url;

    private Properties info;

    private final Driver driver;

    private PrintWriter logWriter;

    public void setUrl(String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Properties getProperties() {
        Properties copy = new Properties();
        copy.putAll(info);
        return copy;
    }

    public void setProperties(Properties info) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DataSourceImpl() {
        //No-arg constructor required by the standard
        this(null, new Properties());
    }

    public DataSourceImpl(String url, Properties info) {
        this.url = url;
        this.info = info;
        this.driver = new Driver(this);
    }

    @Override
    public Connection getConnection() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Connection getConnection(String username, String password) throws SQLException {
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

    @Override
    public Logger getParentLogger() throws SQLFeatureNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
