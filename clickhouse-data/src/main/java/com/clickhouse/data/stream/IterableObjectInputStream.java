package com.clickhouse.data.stream;

import java.io.IOException;
import java.util.Iterator;
import java.util.function.Function;
import com.clickhouse.data.ClickHouseByteBuffer;
import com.clickhouse.data.ClickHouseChecker;

@Deprecated
public class IterableObjectInputStream<T> extends AbstractByteArrayInputStream {

    private final Function<T, byte[]> func;

    private final Iterator<T> it;

    public IterableObjectInputStream(Iterable<T> source, Function<T, byte[]> converter, Runnable postCloseAction) {
        super(null, null, postCloseAction);
        func = ClickHouseChecker.nonNull(converter, "Converter");
        it = ClickHouseChecker.nonNull(source, "Source").iterator();
    }

    @Override
    protected int updateBuffer() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
