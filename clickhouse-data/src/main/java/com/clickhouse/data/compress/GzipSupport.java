package com.clickhouse.data.compress;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import com.clickhouse.data.ClickHouseCompression;
import com.clickhouse.data.ClickHouseCompressionAlgorithm;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHousePassThruStream;
import com.clickhouse.data.stream.WrappedInputStream;
import com.clickhouse.data.stream.WrappedOutputStream;

@Deprecated
public final class GzipSupport {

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
            new org.apache.commons.compress.compressors.gzip.GzipParameters();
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

        private static final ClickHouseCompressionAlgorithm instance = ClickHouseCompressionAlgorithm.createInstance("gzip_lib_detection", PreferredImpl.class, DefaultImpl.class);

        private Factory() {
        }
    }

    private static int normalize(int level) {
        return level < -1 || level > 9 ? Deflater.DEFAULT_COMPRESSION : level;
    }

    public static ClickHouseCompressionAlgorithm getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private GzipSupport() {
    }
}
