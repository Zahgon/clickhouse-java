package com.clickhouse.data.compress;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import com.clickhouse.data.ClickHouseCompression;
import com.clickhouse.data.ClickHouseCompressionAlgorithm;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHousePassThruStream;
import com.clickhouse.data.stream.WrappedInputStream;
import com.clickhouse.data.stream.WrappedOutputStream;

@Deprecated
public final class SnappySupport {

    public static class DefaultImpl implements ClickHouseCompressionAlgorithm {

        @Override
        public ClickHouseOutputStream compress(ClickHousePassThruStream stream, OutputStream output, int bufferSize, int level, Runnable postCloseAction) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseInputStream decompress(ClickHousePassThruStream stream, InputStream input, int bufferSize, int level, Runnable postCloseAction) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseCompression getAlgorithm() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class PreferredImpl implements ClickHouseCompressionAlgorithm {

        public PreferredImpl() {
            // NOSONAR
            new org.xerial.snappy.Snappy();
        }

        @Override
        public ClickHouseOutputStream compress(ClickHousePassThruStream stream, OutputStream output, int bufferSize, int level, Runnable postCloseAction) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseInputStream decompress(ClickHousePassThruStream stream, InputStream input, int bufferSize, int level, Runnable postCloseAction) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseCompression getAlgorithm() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class Factory {

        private static final ClickHouseCompressionAlgorithm instance = ClickHouseCompressionAlgorithm.createInstance("snappy_lib_detection", PreferredImpl.class, DefaultImpl.class);

        private Factory() {
        }
    }

    static final int MIN_BLOCK_SIZE = 1024;

    static final int DEFAULT_BLOCK_SIZE = 32 * 1024;

    private static int normalize(int level) {
        return level < MIN_BLOCK_SIZE ? DEFAULT_BLOCK_SIZE : (level - level % 1024);
    }

    public static ClickHouseCompressionAlgorithm getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private SnappySupport() {
    }
}
