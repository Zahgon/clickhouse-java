package com.clickhouse.data.stream;

import com.clickhouse.data.ClickHouseByteBuffer;
import com.clickhouse.data.ClickHouseChecker;
import java.io.IOException;
import java.util.Queue;

@Deprecated
public class ByteArrayQueueInputStream extends AbstractByteArrayInputStream {

    private final Queue<byte[]> queue;

    public ByteArrayQueueInputStream(Queue<byte[]> queue, Runnable postCloseAction) {
        super(null, null, postCloseAction);
        this.queue = ClickHouseChecker.nonNull(queue, "queue");
        ;
    }

    @Override
    protected int updateBuffer() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
