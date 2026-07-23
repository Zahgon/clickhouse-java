package com.clickhouse.jdbc;

import com.clickhouse.client.api.ClientConfigProperties;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.jdbc.internal.ExceptionUtils;
import com.clickhouse.jdbc.internal.JdbcConfiguration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.DriverPropertyInfo;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * JDBC driver for ClickHouse.
 */
public class Driver implements java.sql.Driver {

    private static final Logger log = LoggerFactory.getLogger(Driver.class);

    private static final String driverVersion;

    private static final int majorVersion;

    private static final int minorVersion;

    private final DataSourceImpl dataSource;

    public static String frameworksDetected = null;

    public static class FrameworksDetection {

        private static final List<String> FRAMEWORKS_TO_DETECT = Arrays.asList("apache.spark", "apache.flink", "apache.nifi");

        static volatile String frameworksDetected = null;

        private FrameworksDetection() {
        }

        public static String getFrameworksDetected() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static final String DRIVER_CLIENT_NAME = "jdbc-v2/";

    static {
        log.debug("Initializing ClickHouse JDBC driver V2");
        driverVersion = ClickHouseClientOption.readVersionFromResource("jdbc-v2-version.properties");
        log.debug("ClickHouse JDBC driver version: {}", driverVersion);
        int[] versions = parseVersion(driverVersion);
        majorVersion = versions[0];
        minorVersion = versions[1];
        //Load the driver
        //load(); //Commented out to avoid loading the driver multiple times, because we're referenced in V1
    }

    public Driver() {
        this.dataSource = null;
    }

    public Driver(DataSourceImpl dataSourceImpl) {
        this.dataSource = dataSourceImpl;
    }

    public static void load() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void unload() {
        throw new UnsupportedOperationException("STUB: not implemented");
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

    public static int getDriverMajorVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMajorVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getDriverMinorVersion() {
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

    public static String chSettingKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public java.util.logging.Logger getParentLogger() throws SQLFeatureNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getLibraryVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Driver INSTANCE = new Driver();

    public static int[] parseVersion(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
