package com.clickhouse.benchmark.clients;

import com.clickhouse.benchmark.data.SyntheticDataSet;
import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.data_formats.internal.BinaryStreamReader;
import com.clickhouse.client.api.data_formats.internal.SerializerUtils;
import com.clickhouse.client.api.query.QueryResponse;
import com.clickhouse.client.api.query.QuerySettings;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.format.BinaryDataProcessor;
import com.clickhouse.data.format.BinaryStreamUtils;
import com.clickhouse.data.value.ClickHouseDateTimeValue;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.infra.Blackhole;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.time.LocalDateTime;
import java.util.TimeZone;

public class DataTypes extends BenchmarkBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(DataTypes.class);

    @Setup(Level.Iteration)
    public void setUpIteration(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void readDateTimeV1(DataState dataState, Blackhole blackhole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void readDateTimeV2(DataState dataState, Blackhole blackhole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void DateTimeSerializerV1(DataState dataState, Blackhole blackhole) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void DateTimeSerializerV2(DataState dataState, Blackhole blackhole) {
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
