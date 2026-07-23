package com.clickhouse.data.stream;

import java.io.IOException;
import java.io.OutputStream;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseDataConfig;
import com.clickhouse.data.ClickHousePassThruStream;

/**
 * Wrapper of {@link java.io.OutputStream}.
 */
@Deprecated
public class WrappedOutputStream extends AbstractByteArrayOutputStream {

    private final OutputStream output;

    @Override
    protected void flushBuffer(byte[] bytes, int offset, int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public WrappedOutputStream(ClickHousePassThruStream stream, OutputStream out, int bufferSize, Runnable postCloseAction) {
        super(stream, ClickHouseDataConfig.getBufferSize(bufferSize), postCloseAction);
        output = ClickHouseChecker.nonNull(out, "OutputStream");
    }

    @Override
    public void flush() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
