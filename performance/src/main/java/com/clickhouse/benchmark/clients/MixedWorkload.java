package com.clickhouse.benchmark.clients;

import com.clickhouse.client.ClickHouseClient;
import com.clickhouse.client.ClickHouseResponse;
import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.data_formats.ClickHouseBinaryFormatReader;
import com.clickhouse.client.api.data_formats.RowBinaryFormatWriter;
import com.clickhouse.client.api.insert.InsertResponse;
import com.clickhouse.client.api.insert.InsertSettings;
import com.clickhouse.client.api.query.QueryResponse;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.data.ClickHouseDataProcessor;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.ClickHouseSerializer;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Group;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.TearDown;
import org.openjdk.jmh.annotations.Threads;
import org.openjdk.jmh.infra.Blackhole;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import static com.clickhouse.benchmark.TestEnvironment.getServer;

@Threads(3)
@State(Scope.Benchmark)
public class MixedWorkload extends BenchmarkBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(MixedWorkload.class);

    private static final int LIMIT = 10000;

    private ClickHouseClient clientV1Shared;

    private Client clientV2Shared;

    @Setup(Level.Trial)
    public void setUpTrial() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @TearDown(Level.Trial)
    public void tearDownTrial() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @TearDown(Level.Iteration)
    public void teardownIteration(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    @Group("mixed_v1")
    public void insertV1(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    @Group("mixed_v1")
    public void insertV1RowBinary(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    @Group("mixed_v1")
    public void queryV1(DataState dataState, Blackhole blackhole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    @Group("mixed_v2")
    public void insertV2(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    @Group("mixed_v2")
    public void insertV2RowBinary(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    @Group("mixed_v2")
    public void queryV2(DataState dataState, Blackhole blackhole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
