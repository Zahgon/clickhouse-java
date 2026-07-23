package com.clickhouse.data.stream;

import java.io.EOFException;
import java.io.IOException;
import com.clickhouse.data.ClickHouseByteBuffer;
import com.clickhouse.data.ClickHouseDataUpdater;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseOutputStream;

/**
 * Empty input stream produces nothing and it can never be closed.
 */
@Deprecated
public final class EmptyInputStream extends ClickHouseInputStream {

    public static final EmptyInputStream INSTANCE = new EmptyInputStream();

    private EmptyInputStream() {
        super(null, null, null);
    }

    @Override
    protected ClickHouseByteBuffer getBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ClickHouseByteBuffer nextBuffer() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int peek() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long pipe(ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte readByte() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteBuffer readBufferUntil(byte[] separator) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteBuffer readCustom(ClickHouseDataUpdater reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read(byte[] b, int off, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int available() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long skip(long n) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
