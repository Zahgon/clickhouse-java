package com.clickhouse.data.stream;

import java.io.IOException;
import java.util.Iterator;
import com.clickhouse.data.ClickHouseByteBuffer;
import com.clickhouse.data.ClickHouseChecker;

@Deprecated
public class IterableByteArrayInputStream extends AbstractByteArrayInputStream {

    private final Iterator<byte[]> it;

    public IterableByteArrayInputStream(Iterable<byte[]> source, Runnable postCloseAction) {
        super(null, null, postCloseAction);
        it = ClickHouseChecker.nonNull(source, "Source").iterator();
    }

    @Override
    protected int updateBuffer() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
