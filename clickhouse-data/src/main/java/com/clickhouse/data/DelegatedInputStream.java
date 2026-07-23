package com.clickhouse.data;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;

@Deprecated
final class DelegatedInputStream extends ClickHouseInputStream {

    private final ClickHouseInputStream input;

    @Override
    protected ClickHouseByteBuffer getBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ClickHouseByteBuffer nextBuffer() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    DelegatedInputStream(ClickHousePassThruStream stream, ClickHouseInputStream input, OutputStream copyTo, Runnable postCloseAction) {
        super(stream, copyTo, postCloseAction);
        this.input = ClickHouseChecker.nonNull(input, TYPE_NAME);
    }

    DelegatedInputStream(ClickHouseDataConfig config, ClickHouseWriter writer) {
        super(null, null, null);
        if (writer == null) {
            throw new IllegalArgumentException("Non-null writer is required");
        }
        final ClickHousePipedOutputStream stream;
        if (config != null) {
            // NOSONAR
            stream = ClickHouseDataStreamFactory.getInstance().createPipedOutputStream(config, writer);
        } else {
            stream = // NOSONAR
            ClickHouseDataStreamFactory.getInstance().// NOSONAR
            createPipedOutputStream(ClickHouseDataConfig.DEFAULT_WRITE_BUFFER_SIZE, 0, ClickHouseDataConfig.DEFAULT_TIMEOUT, writer);
        }
        this.input = stream.getInputStream();
    }

    DelegatedInputStream(ClickHouseWriter writer) {
        this(null, writer);
    }

    @Override
    public int peek() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long pipe(ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte readByte() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteBuffer readBufferUntil(byte[] separator) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseByteBuffer readCustom(ClickHouseDataUpdater reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read(byte[] b, int off, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseFile getUnderlyingFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHousePassThruStream getUnderlyingStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int available() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long skip(long n) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<ClickHouseByteBuffer> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
