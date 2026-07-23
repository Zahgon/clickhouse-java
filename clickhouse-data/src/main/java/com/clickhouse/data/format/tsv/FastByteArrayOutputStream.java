package com.clickhouse.data.format.tsv;

import java.io.DataOutput;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;

/**
 * Not synchronized quick version of {@link java.io.ByteArrayOutputStream}
 */
@Deprecated
public final class FastByteArrayOutputStream extends OutputStream {

    /**
     * The buffer where data is stored.
     */
    private byte[] buf;

    /**
     * The number of valid bytes in the buffer.
     */
    private int count;

    /**
     * Creates a new byte array output stream. The buffer capacity is initially 32
     * bytes, though its size increases if necessary.
     */
    public FastByteArrayOutputStream() {
        this(1024);
    }

    /**
     * Creates a new byte array output stream, with a buffer capacity of the
     * specified size, in bytes.
     *
     * @param size the initial size.
     * @exception IllegalArgumentException if size is negative.
     */
    public FastByteArrayOutputStream(int size) {
        super();
        if (size < 0) {
            throw new IllegalArgumentException("Negative initial size: " + size);
        }
        buf = new byte[size];
    }

    private int ensureCapacity(int datalen) {
        int newcount = count + datalen;
        if (newcount > buf.length) {
            buf = Arrays.copyOf(buf, Math.max(buf.length << 1, newcount));
        }
        return newcount;
    }

    @Override
    public void write(int b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(byte[] b, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] toByteArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTo(OutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void copyFrom(FastByteArrayInputStream source, int offset, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void copyTo(OutputStream dest) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void copyTo(DataOutput dest) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FastByteArrayInputStream convertToInputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteBuffer toByteBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
