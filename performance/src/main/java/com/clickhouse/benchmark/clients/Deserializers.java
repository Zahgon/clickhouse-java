package com.clickhouse.benchmark.clients;

import com.clickhouse.client.ClickHouseConfig;
import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.data_formats.RowBinaryWithNamesAndTypesFormatReader;
import com.clickhouse.client.api.data_formats.internal.BinaryStreamReader;
import com.clickhouse.client.api.query.QueryResponse;
import com.clickhouse.client.api.query.QuerySettings;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataProcessor;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.format.ClickHouseRowBinaryProcessor;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.infra.Blackhole;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public class Deserializers extends BenchmarkBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(Deserializers.class);

    @Setup(Level.Iteration)
    public void setUpIteration(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void DeserializerOutputStreamV1(DataState dataState, Blackhole blackhole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void DeserializerOutputStreamV2(DataState dataState, Blackhole blackhole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
