package com.clickhouse.data;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Path;

/**
 * Wrapper of {@link java.io.File} with additional information like compression
 * and format.
 */
@Deprecated
public class ClickHouseFile extends ClickHousePassThruStream {

    private static final long serialVersionUID = -2641191818870839568L;

    private static final String FILE_TYPE_NAME = "File";

    /**
     * Null file which has no compression and format.
     */
    public static final ClickHouseFile NULL = new ClickHouseFile(null, ClickHouseCompression.NONE, ClickHouseDataConfig.DEFAULT_READ_COMPRESS_LEVEL, null);

    public static ClickHouseFile of(File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseFile of(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseFile of(String file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseFile of(String file, ClickHouseCompression compression, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseFile of(String file, ClickHouseCompression compression, int compressionLevel, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseFile of(File file, ClickHouseCompression compression, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseFile of(File file, ClickHouseCompression compression, int compressionLevel, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseFile of(ClickHousePassThruStream stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseFile of(ClickHouseInputStream input, ClickHouseCompression compression, int compressionLevel, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseFile of(InputStream input, ClickHouseCompression compression, int compressionLevel, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final File file;

    protected ClickHouseFile(File file, ClickHouseCompression compress, int compressLevel, ClickHouseFormat format) {
        super(null, null, compress, compressLevel, format);
        this.file = file;
    }

    @Override
    public ClickHouseInputStream getInputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseInputStream newInputStream(int bufferSize, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOutputStream getOutputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOutputStream newOutputStream(int bufferSize, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public File getFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRecognized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
