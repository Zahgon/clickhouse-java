package com.clickhouse.data.stream;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import com.clickhouse.data.ClickHouseByteBuffer;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseDataConfig;
import com.clickhouse.data.ClickHouseDataUpdater;
import com.clickhouse.data.ClickHouseFile;
import com.clickhouse.data.ClickHouseOutputStream;

/**
 * Wrapper of {@link java.io.InputStream} with length limitation. Unlike
 * {@link WrappedInputStream}, the inner input stream remains open after calling
 * close().
 */
@Deprecated
public class RestrictedInputStream extends AbstractByteArrayInputStream {

    private final InputStream in;

    private long length;

    @Override
    protected int updateBuffer() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RestrictedInputStream(ClickHouseFile file, InputStream input, int bufferSize, long length, Runnable postCloseAction) {
        super(file, null, postCloseAction);
        this.in = ClickHouseChecker.nonNull(input, "InputStream");
        // fixed buffer
        this.buffer = new byte[ClickHouseDataConfig.getBufferSize(bufferSize)];
        this.length = ClickHouseChecker.notLessThan(length, "Length", 0L);
        this.position = 0;
        this.limit = 0;
    }

    @Override
    public ClickHouseByteBuffer readCustom(ClickHouseDataUpdater reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long pipe(ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final long getRemaining() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
