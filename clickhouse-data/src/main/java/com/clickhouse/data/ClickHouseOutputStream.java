package com.clickhouse.data;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import com.clickhouse.data.stream.DeferredOutputStream;
import com.clickhouse.data.stream.EmptyOutputStream;
import com.clickhouse.data.stream.WrappedOutputStream;

/**
 * Extended output stream for write optimization. It also acts as a factory
 * class providing static methods for creating output stream as needed.
 */
@Deprecated
public abstract class ClickHouseOutputStream extends OutputStream {

    protected static final String ERROR_NULL_BYTES = "Non-null byte array is required";

    protected static final String ERROR_REUSE_BUFFER = "Please pass a different byte array instead of the same internal buffer for reading";

    protected static final String ERROR_STREAM_CLOSED = "Output stream has been closed";

    public static final String TYPE_NAME = "OutputStream";

    public static final int DEFAULT_BUFFER_SIZE = 4096;

    static ClickHouseOutputStream wrap(ClickHousePassThruStream stream, OutputStream output, int bufferSize, ClickHouseCompression compression, int compressionLevel, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseOutputStream empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseOutputStream of(ClickHouseDeferredValue<OutputStream> deferredOutput, int bufferSize, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseOutputStream of(ClickHousePassThruStream stream, int bufferSize, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseOutputStream of(OutputStream output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseOutputStream of(OutputStream output, int bufferSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseOutputStream of(OutputStream output, int bufferSize, ClickHouseCompression compression, int level, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final ClickHousePassThruStream stream;

    protected final Runnable postCloseAction;

    protected volatile boolean closed;

    protected ClickHouseOutputStream(ClickHousePassThruStream stream, Runnable postCloseAction) {
        this.stream = stream != null ? stream : ClickHousePassThruStream.NULL;
        this.postCloseAction = postCloseAction;
        this.closed = false;
    }

    protected void ensureOpen() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseFile getUnderlyingFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHousePassThruStream getUnderlyingStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasUnderlyingStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Transfers bytes into output stream without creating a copy.
     *
     * @param bytes non-null byte array
     * @return current output stream
     * @throws IOException when failed to write value into output stream, not able
     *                     to sent all bytes, or operate on a closed stream
     * @deprecated will be dropped in 0.5, please use
     *             {@link #writeBuffer(ClickHouseByteBuffer)} instead
     */
    @Deprecated
    public final ClickHouseOutputStream transferBytes(byte[] bytes) throws IOException {
        return transferBytes(bytes, 0, bytes.length);
    }

    /**
     * Transfer bytes into output stream without creating a copy.
     *
     * @param buffer non-null byte buffer
     * @param length bytes to write
     * @return current output stream
     * @throws IOException when failed to write value into output stream, not able
     *                     to sent all bytes, or operate on a closed stream
     * @deprecated will be dropped in 0.5, please use
     *             {@link #writeBuffer(ClickHouseByteBuffer)} instead
     */
    @Deprecated
    public ClickHouseOutputStream transferBytes(ByteBuffer buffer, int length) throws IOException {
        if (buffer == null || length < 0) {
            throw new IllegalArgumentException("Non-null ByteBuffer and positive length are required");
        }
        byte[] bytes;
        if (buffer.hasArray()) {
            bytes = buffer.array();
        } else {
            bytes = new byte[length];
            buffer.get(bytes);
        }
        return transferBytes(bytes, 0, length);
    }

    /**
     * Transfers the given bytes into output stream, without creating a copy as in
     * {@link #writeBytes(byte[], int, int)}.
     *
     * @param bytes  non-null byte array
     * @param offset offset of the byte array
     * @param length bytes to write
     * @return current output stream
     * @throws IOException when failed to write value into output stream, not able
     *                     to sent all bytes, or operate on a closed stream
     * @deprecated will be dropped in 0.5, please use
     *             {@link #writeBuffer(ClickHouseByteBuffer)} instead
     */
    @Deprecated
    public abstract ClickHouseOutputStream transferBytes(byte[] bytes, int offset, int length) throws IOException;

    @Override
    public final void write(int b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void write(byte[] b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void write(byte[] b, int off, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseOutputStream writeBoolean(boolean b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a single byte into output stream.
     *
     * @param b byte to write
     * @return current output stream
     * @throws IOException when failed to write value into output stream, not able
     *                     to sent all bytes, or operate on a closed stream
     */
    public abstract ClickHouseOutputStream writeByte(byte b) throws IOException;

    public ClickHouseOutputStream writeBytes(ByteBuffer buffer, int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ClickHouseOutputStream writeBytes(byte[] bytes) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes copy of given bytes into output stream.
     *
     * @param bytes  non-null byte array
     * @param offset offset of the byte array
     * @param length bytes to write
     * @return current output stream
     * @throws IOException when failed to write value into output stream, not able
     *                     to sent all bytes, or operate on a closed stream
     */
    public abstract ClickHouseOutputStream writeBytes(byte[] bytes, int offset, int length) throws IOException;

    public ClickHouseOutputStream writeBuffer(ClickHouseByteBuffer buffer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes bytes using custom writer.
     *
     * @param writer non-null data writer
     * @return current output stream
     * @throws IOException when failed to write value into output stream, not able
     *                     to sent all bytes, or operate on a closed stream
     */
    public abstract ClickHouseOutputStream writeCustom(ClickHouseDataUpdater writer) throws IOException;

    public ClickHouseOutputStream writeString(String value, Charset charset) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseOutputStream writeAsciiString(String value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseOutputStream writeUnicodeString(String value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseOutputStream writeVarInt(int value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseOutputStream writeUnsignedVarInt(long value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
