package com.clickhouse.examples.jdbc;

import com.clickhouse.jdbc.ClickHouseDataSource;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.Properties;

public class Basic {

    private static final Logger log = LoggerFactory.getLogger(Basic.class);

    static final String TABLE_NAME = "jdbc_example_basic";

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void createTable(String url, Properties properties) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void insertDateWithPreparedStatement(String url, Properties properties) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void printInsertedData(String url, Properties properties) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void usedPooledConnection(String url, Properties properties) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void setClientSettings(Properties properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
