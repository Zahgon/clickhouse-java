package com.clickhouse.benchmark.clients;

import com.clickhouse.client.api.data_formats.RowBinaryFormatWriter;
import com.clickhouse.data.ClickHouseDataProcessor;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.ClickHouseSerializer;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.infra.Blackhole;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.OutputStream;
import java.util.List;

public class Serializers extends BenchmarkBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(Serializers.class);

    @Benchmark
    public void SerializerOutputStreamV1(DataState dataState, Blackhole blackhole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void SerializerOutputStreamV2(DataState dataState, Blackhole blackhole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class BlackholeOutputStream extends OutputStream {

        private final Blackhole blackhole;

        public long count = 0;

        public BlackholeOutputStream(Blackhole blackhole) {
            this.blackhole = blackhole;
        }

        @Override
        public void write(int b) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void write(byte[] b) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void write(byte[] b, int off, int len) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void flush() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
