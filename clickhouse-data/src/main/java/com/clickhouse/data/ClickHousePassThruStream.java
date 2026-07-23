package com.clickhouse.data;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;

/**
 * This class encapsulates custom input and output stream to ensure no
 * compression/decompression will be applied during execution.
 */
@Deprecated
public class ClickHousePassThruStream implements Serializable {

    private static final long serialVersionUID = -879012829388929569L;

    public static final String TYPE_NAME = "Pass-thru Stream";

    public static final String ERROR_NO_INPUT = "Pass-thru stream does not have input";

    public static final String ERROR_NO_OUTPUT = "Pass-thru stream does not have output";

    /**
     * Null stream which has no compression and format.
     */
    public static final ClickHousePassThruStream NULL = new ClickHousePassThruStream(null, null, ClickHouseCompression.NONE, ClickHouseDataConfig.DEFAULT_COMPRESS_LEVEL, null);

    public static ClickHousePassThruStream of(InputStream in, ClickHouseCompression compression, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHousePassThruStream of(InputStream in, ClickHouseCompression compression, int compressionLevel, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHousePassThruStream of(ClickHouseWriter writer, ClickHouseCompression compression, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHousePassThruStream of(ClickHouseWriter writer, ClickHouseCompression compression, int compressionLevel, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHousePassThruStream of(OutputStream out, ClickHouseCompression compression, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHousePassThruStream of(OutputStream out, ClickHouseCompression compression, int compressionLevel, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHousePassThruStream of(InputStream in, OutputStream out, ClickHouseCompression compression, int compressionLevel, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final transient InputStream input;

    private final transient OutputStream output;

    private final ClickHouseCompression compression;

    private final int compressionLevel;

    private final ClickHouseFormat format;

    protected ClickHousePassThruStream(InputStream in, OutputStream out, ClickHouseCompression compression, int compressionLevel, ClickHouseFormat format) {
        this.input = in;
        this.output = out;
        this.compression = compression;
        this.compressionLevel = compressionLevel;
        this.format = format;
    }

    public ClickHouseInputStream getInputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseInputStream newInputStream(int bufferSize, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseOutputStream getOutputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseOutputStream newOutputStream(int bufferSize, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseCompression getCompressionAlgorithm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCompressionLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseFormat getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasCompression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCompressed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
