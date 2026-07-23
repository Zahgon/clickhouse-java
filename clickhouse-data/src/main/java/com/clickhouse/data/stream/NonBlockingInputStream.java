package com.clickhouse.data.stream;

import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseUtils;

@Deprecated
public class NonBlockingInputStream extends AbstractByteBufferInputStream {

    private final AdaptiveQueue<ByteBuffer> queue;

    private final long timeout;

    public NonBlockingInputStream(AdaptiveQueue<ByteBuffer> queue, long timeout, Runnable postCloseAction) {
        super(null, null, postCloseAction);
        this.queue = ClickHouseChecker.nonNull(queue, "Queue");
        this.timeout = timeout < 0L ? 0L : timeout;
    }

    @Override
    protected int updateBuffer() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
