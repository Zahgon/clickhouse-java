package com.clickhouse.data.stream;

import java.io.IOException;
import com.clickhouse.data.ClickHouseDataUpdater;
import com.clickhouse.data.ClickHouseOutputStream;

/**
 * Empty output stream consumes nothing and it can never be closed.
 */
@Deprecated
public final class EmptyOutputStream extends ClickHouseOutputStream {

    public static final EmptyOutputStream INSTANCE = new EmptyOutputStream();

    private EmptyOutputStream() {
        super(null, null);
    }

    @Override
    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOutputStream transferBytes(byte[] bytes, int offset, int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOutputStream writeByte(byte b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOutputStream writeBytes(byte[] bytes, int offset, int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseOutputStream writeCustom(ClickHouseDataUpdater writer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
