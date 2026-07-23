package com.clickhouse.data.format.tsv;

import java.io.IOException;
import java.io.InputStream;

/**
 * Not synchronized quick version of {@link java.io.ByteArrayInputStream}
 */
@Deprecated
public final class FastByteArrayInputStream extends InputStream {

    private final byte[] buf;

    private int pos;

    private final int count;

    public FastByteArrayInputStream(byte[] buf) {
        this.buf = buf;
        pos = 0;
        count = buf.length;
    }

    /**
     * Special constructor fo creating InputStream over not fully filled array
     *
     * @param buf   byte array
     * @param count number of filled elements
     */
    public FastByteArrayInputStream(byte[] buf, int count) {
        this.buf = buf;
        pos = 0;
        this.count = count;
    }

    @Override
    public int read() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read(byte[] b, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long skip(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int available() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean markSupported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getBuf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
