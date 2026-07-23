package com.clickhouse.benchmark.clients;

import com.clickhouse.benchmark.data.DataSet;
import com.clickhouse.client.api.internal.ClickHouseLZ4OutputStream;
import com.clickhouse.client.internal.net.jpountz.lz4.LZ4Factory;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.stream.Lz4OutputStream;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Setup;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.ByteArrayOutputStream;

public class Compression extends BenchmarkBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(Compression.class);

    // 64K
    static final int COMPRESS_BUFFER_SIZE = 64 * 1024;

    private static final LZ4Factory factory = LZ4Factory.fastestInstance();

    @Setup(Level.Invocation)
    public void setup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void CompressingOutputStreamV1(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void CompressingOutputStreamV2(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
