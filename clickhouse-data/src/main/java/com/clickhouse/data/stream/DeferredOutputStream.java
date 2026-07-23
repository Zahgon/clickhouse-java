package com.clickhouse.data.stream;

import java.io.IOException;
import java.io.OutputStream;
import com.clickhouse.data.ClickHouseDeferredValue;

@Deprecated
public final class DeferredOutputStream extends OutputStream {

    private final ClickHouseDeferredValue<OutputStream> ref;

    private OutputStream out;

    protected OutputStream getOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeferredOutputStream(ClickHouseDeferredValue<OutputStream> out) {
        this.ref = out;
        this.out = null;
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(int b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
