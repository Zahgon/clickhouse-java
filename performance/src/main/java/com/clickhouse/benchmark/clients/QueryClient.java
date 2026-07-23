package com.clickhouse.benchmark.clients;

import com.clickhouse.client.ClickHouseResponse;
import com.clickhouse.client.api.data_formats.ClickHouseBinaryFormatReader;
import com.clickhouse.client.api.query.QueryResponse;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.ClickHouseValue;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import static com.clickhouse.benchmark.TestEnvironment.getServer;

@State(Scope.Benchmark)
public class QueryClient extends BenchmarkBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(QueryClient.class);

    @Benchmark
    public void queryV1(DataState dataState, Blackhole blackhole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void queryV2(DataState dataState, Blackhole blackhole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void queryV1WithTypes(DataState dataState, Blackhole blackhole) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void queryV2WithTypes(DataState dataState, Blackhole blackhole) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
