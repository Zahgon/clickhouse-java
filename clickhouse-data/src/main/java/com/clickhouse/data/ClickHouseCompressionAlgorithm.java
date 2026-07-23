package com.clickhouse.data;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import com.clickhouse.config.ClickHouseDefaultOption;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.data.compress.BrotliSupport;
import com.clickhouse.data.compress.Bz2Support;
import com.clickhouse.data.compress.DeflateSupport;
import com.clickhouse.data.compress.GzipSupport;
import com.clickhouse.data.compress.Lz4Support;
import com.clickhouse.data.compress.NoneSupport;
import com.clickhouse.data.compress.SnappySupport;
import com.clickhouse.data.compress.XzSupport;
import com.clickhouse.data.compress.ZstdSupport;

@Deprecated
public interface ClickHouseCompressionAlgorithm {

    static final String ERROR_FAILED_TO_WRAP_INPUT = "Failed to wrap input stream";

    static final String ERROR_FAILED_TO_WRAP_OUTPUT = "Failed to wrap output stream";

    static final String ERROR_UNSUPPORTED_COMPRESS_ALG = "%s is not supported. Please disable decompression(decompress=0), modify the algorithm(e.g. decompress_algorithm=gzip), or add the missing libraries to the classpath.";

    static final String ERROR_UNSUPPORTED_DECOMPRESS_ALG = "%s is not supported. Please disable compression(compress=0), modify the algorithm(e.g. compress_algorithm=gzip), or add the missing libraries to the classpath.";

    static final ClickHouseOption COMPRESSION_LIB_DETECTION = new ClickHouseDefaultOption("compression_lib_detection", true);

    static ClickHouseCompressionAlgorithm createInstance(String option, Class<? extends ClickHouseCompressionAlgorithm> preferredClass, Class<? extends ClickHouseCompressionAlgorithm> defaultClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseInputStream createInputStream(ClickHousePassThruStream stream, InputStream input, int bufferSize, ClickHouseCompression compression, int level, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseOutputStream createOutputStream(ClickHousePassThruStream stream, OutputStream output, int bufferSize, ClickHouseCompression compression, int level, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseCompressionAlgorithm of(ClickHouseCompression compression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseInputStream decompress(ClickHousePassThruStream stream, InputStream input, int bufferSize, int level, Runnable postCloseAction) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseOutputStream compress(ClickHousePassThruStream stream, OutputStream output, int bufferSize, int level, Runnable postCloseAction) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ClickHouseCompression getAlgorithm();
}
