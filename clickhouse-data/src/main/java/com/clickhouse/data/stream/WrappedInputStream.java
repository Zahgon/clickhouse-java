package com.clickhouse.data.stream;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import com.clickhouse.data.ClickHouseByteBuffer;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseDataConfig;
import com.clickhouse.data.ClickHouseDataUpdater;
import com.clickhouse.data.ClickHousePassThruStream;

/**
 * Wrapper of {@link java.io.InputStream} with buffer.
 */
@Deprecated
public class WrappedInputStream extends AbstractByteArrayInputStream {

    private final InputStream in;

    @Override
    protected int updateBuffer() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public WrappedInputStream(ClickHousePassThruStream stream, InputStream input, int bufferSize, Runnable postCloseAction) {
        super(stream, null, postCloseAction);
        in = ClickHouseChecker.nonNull(input, "InputStream");
        // fixed buffer
        buffer = new byte[ClickHouseDataConfig.getBufferSize(bufferSize)];
        position = 0;
        limit = 0;
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteBuffer readCustom(ClickHouseDataUpdater reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
