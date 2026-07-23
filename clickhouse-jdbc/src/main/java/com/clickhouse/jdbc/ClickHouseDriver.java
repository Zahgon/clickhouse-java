package com.clickhouse.jdbc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.Connection;
import java.sql.DriverPropertyInfo;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.Properties;

@Deprecated
public class ClickHouseDriver implements java.sql.Driver {

    private static final Logger log = LoggerFactory.getLogger(ClickHouseDriver.class);

    private java.sql.Driver driver;

    private boolean urlFlagSent;

    static {
        load();
    }

    public ClickHouseDriver() {
        log.debug("ClickHouse JDBC driver version: {}", ClickHouseDriver.class.getPackage().getImplementationVersion());
        urlFlagSent = false;
        this.driver = getDriver(null);
    }

    public static void load() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void unload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isV2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isV2(String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private java.sql.Driver getDriver(String url) {
        if (urlFlagSent && driver != null) {
            // if the URL flag was sent, we don't need to check the URL again
            return driver;
        }
        if (isV2(url)) {
            log.debug("v2 driver");
            driver = new com.clickhouse.jdbc.Driver();
        } else {
            log.debug("v1 driver");
            driver = new DriverV1();
        }
        return driver;
    }

    @Override
    public Connection connect(String url, Properties info) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean acceptsURL(String url) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DriverPropertyInfo[] getPropertyInfo(String url, Properties info) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMajorVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMinorVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean jdbcCompliant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public java.util.logging.Logger getParentLogger() throws SQLFeatureNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
