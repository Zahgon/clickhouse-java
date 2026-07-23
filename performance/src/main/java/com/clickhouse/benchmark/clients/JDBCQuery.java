package com.clickhouse.benchmark.clients;

import com.clickhouse.data.ClickHouseColumn;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.infra.Blackhole;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCQuery extends BenchmarkBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(JDBCQuery.class);

    void selectData(Connection connection, DataState dataState, Blackhole blackhole) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void selectJDBCV1(DataState dataState, Blackhole blackhole) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void selectJDBCV2(DataState dataState, Blackhole blackhole) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void selectDataUseNames(Connection connection, DataState dataState, Blackhole blackhole) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void selectJDBCV1UseNames(DataState dataState, Blackhole blackhole) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void selectJDBCV2UseName(DataState dataState, Blackhole blackhole) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
