package com.clickhouse.benchmark.clients;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.TearDown;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class JDBCInsert extends BenchmarkBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(JDBCInsert.class);

    @TearDown(Level.Invocation)
    public void verifyRowsInsertedAndCleanup(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void insetData(Connection connection, DataState dataState) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertJDBCV1(DataState dataState) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertJDBCV2(DataState dataState) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
