package com.clickhouse.benchmark.clients;

import com.clickhouse.client.ClickHouseResponse;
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
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.TearDown;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import static com.clickhouse.benchmark.TestEnvironment.getServer;

@State(Scope.Benchmark)
public class InsertClient extends BenchmarkBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(InsertClient.class);

    @TearDown(Level.Invocation)
    public void verifyRowsInsertedAndCleanup(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertV1(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertV2(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertV1Compressed(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertV2Compressed(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertV1RowBinary(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void insertV2RowBinary(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
