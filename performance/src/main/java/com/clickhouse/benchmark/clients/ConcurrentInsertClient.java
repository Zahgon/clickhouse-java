package com.clickhouse.benchmark.clients;

import com.clickhouse.benchmark.data.DataSet;
import com.clickhouse.client.ClickHouseClient;
import com.clickhouse.client.ClickHouseResponse;
import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.data_formats.RowBinaryFormatWriter;
import com.clickhouse.client.api.insert.InsertResponse;
import com.clickhouse.client.api.insert.InsertSettings;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.data.ClickHouseDataProcessor;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.ClickHouseSerializer;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.TearDown;
import org.openjdk.jmh.annotations.Threads;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import static com.clickhouse.benchmark.TestEnvironment.getServer;

@Threads(3)
@State(Scope.Benchmark)
public class ConcurrentInsertClient extends BenchmarkBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConcurrentInsertClient.class);

    private static ClickHouseClient clientV1Shared;

    private static Client clientV2Shared;

    @Setup(Level.Trial)
    public void setUpIteration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @TearDown(Level.Trial)
    public void tearDownIteration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @State(Scope.Thread)
    public static class ThreadLocalState {

        public String createTableName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Setup(Level.Trial)
        public void setup(DataState dataState) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @TearDown(Level.Invocation)
        public void verifyRowsInsertedAndCleanup(DataState dataState) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Benchmark
    public void insertV1(DataState dataState, ThreadLocalState threadLocalState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertV2(DataState dataState, ThreadLocalState threadLocalState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertV1Compressed(DataState dataState, ThreadLocalState threadLocalState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertV2Compressed(DataState dataState, ThreadLocalState threadLocalState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertV1RowBinary(DataState dataState, ThreadLocalState threadLocalState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertV2RowBinary(DataState dataState, ThreadLocalState threadLocalState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
