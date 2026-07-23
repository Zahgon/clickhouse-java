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
public final class ZstdSupport {

    static class DefaultImpl implements ClickHouseCompressionAlgorithm {

        protected int normalize(int level) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseOutputStream compress(ClickHousePassThruStream stream, OutputStream output, int bufferSize, int level, Runnable postCloseAction) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("resource")
        public ClickHouseInputStream decompress(ClickHousePassThruStream stream, InputStream input, int bufferSize, int level, Runnable postCloseAction) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseCompression getAlgorithm() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class Factory {

        private static final ClickHouseCompressionAlgorithm instance = new DefaultImpl();

        private Factory() {
        }
    }

    public static ClickHouseCompressionAlgorithm getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ZstdSupport() {
    }
}
