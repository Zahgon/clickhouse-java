package com.clickhouse.data.stream;

import java.io.IOException;
import java.io.InputStream;
import com.clickhouse.data.ClickHouseDeferredValue;

@Deprecated
public final class DeferredInputStream extends InputStream {

    private final ClickHouseDeferredValue<InputStream> ref;

    private InputStream in;

    protected InputStream getInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeferredInputStream(ClickHouseDeferredValue<InputStream> in) {
        this.ref = in;
        this.in = null;
    }

    @Override
    public int available() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read(byte[] b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read(byte[] b, int off, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long skip(long n) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
