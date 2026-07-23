package com.clickhouse.data;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StreamCorruptedException;
import java.io.UncheckedIOException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;
import com.clickhouse.data.stream.BlockingInputStream;
import com.clickhouse.data.stream.DeferredInputStream;
import com.clickhouse.data.stream.EmptyInputStream;
import com.clickhouse.data.stream.RestrictedInputStream;
import com.clickhouse.data.stream.IterableByteArrayInputStream;
import com.clickhouse.data.stream.IterableByteBufferInputStream;
import com.clickhouse.data.stream.IterableMultipleInputStream;
import com.clickhouse.data.stream.IterableObjectInputStream;
import com.clickhouse.data.stream.WrappedInputStream;

/**
 * Extended input stream for read optimization. Methods like
 * {@link #readBuffer(int)}, {@link #readByte()}, {@link #readBytes(int)}, and
 * {@link #readCustom(ClickHouseDataUpdater)} are added to reduce object
 * creation as well as closing the stream when it reaches end of stream. This
 * class is also responsible for creating various input stream as needed.
 */
@Deprecated
public abstract class ClickHouseInputStream extends InputStream implements Iterable<ClickHouseByteBuffer> {

    protected static final String ERROR_INCOMPLETE_READ = "Reached end of input stream after reading %d of %d bytes";

    protected static final String ERROR_NULL_BYTES = "Non-null byte array is required";

    protected static final String ERROR_REUSE_BUFFER = "Please pass a different byte array instead of the same internal buffer for reading";

    protected static final String ERROR_STREAM_CLOSED = "Input stream has been closed";

    public static final String TYPE_NAME = "InputStream";

    static class ByteBufferIterator implements Iterator<ClickHouseByteBuffer> {

        private final ClickHouseInputStream input;

        private ByteBufferIterator(ClickHouseInputStream input) {
            this.input = input;
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseByteBuffer next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static ClickHouseInputStream wrap(ClickHousePassThruStream stream, InputStream input, int bufferSize, ClickHouseCompression compression, int compressionLevel, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream wrap(InputStream input, int bufferSize, long length, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(BlockingQueue<ByteBuffer> queue, int timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(BlockingQueue<ByteBuffer> queue, int timeout, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(ClickHouseDeferredValue<InputStream> deferredInput, int bufferSize, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(ClickHousePassThruStream stream, int bufferSize, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(ClickHouseWriter writer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(ClickHouseDataConfig config, ClickHouseWriter writer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(InputStream input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(InputStream input, int bufferSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(InputStream input, int bufferSize, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(InputStream input, ClickHouseCompression compression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(InputStream input, int bufferSize, ClickHouseCompression compression, int compressionLevel, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(byte[]... bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(ByteBuffer... buffers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(File... files) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(InputStream... inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(String... strings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseInputStream of(URL... urls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ClickHouseInputStream of(T[] source, Class<T> clazz, Function<T, byte[]> converter, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ClickHouseInputStream of(Iterable<T> source, Class<T> clazz, Function<T, byte[]> converter, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> ClickHouseInputStream of(Iterable<T> source, Class<T> clazz, Function<T, byte[]> converter, int bufferSize, Runnable postCloseAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long pipe(InputStream input, OutputStream output, int bufferSize) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long pipe(InputStream input, OutputStream output, byte[] buffer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static File save(InputStream input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static File save(InputStream input, File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static File save(ClickHouseDataConfig config, InputStream input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static File save(ClickHouseDataConfig config, InputStream input, File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Saves data from the given input stream to a temporary file.
     *
     * @param in         non-null input stream
     * @param bufferSize buffer size
     * @param timeout    timeout in milliseconds
     * @return non-null temporary file
     * @deprecated will be dropped in 0.5, please use {@link #save(InputStream)}
     *             instead
     */
    @Deprecated
    public static File save(InputStream in, int bufferSize, int timeout) {
        return save(null, in, bufferSize, timeout, true);
    }

    /**
     * Saves data from the given input stream to the specified file.
     *
     * @param file         target file, could be null
     * @param in           non-null input stream
     * @param bufferSize   buffer size
     * @param timeout      timeout in milliseconds
     * @param deleteOnExit whether the file should be deleted after JVM exit
     * @return non-null file
     * @deprecated will be dropped in 0.5, please use
     *             {@link #save(InputStream, File)} instead
     */
    @Deprecated
    public static File save(File file, InputStream in, int bufferSize, int timeout, boolean deleteOnExit) {
        final File tmp;
        if (file != null) {
            tmp = file;
            if (deleteOnExit) {
                tmp.deleteOnExit();
            }
        } else {
            try {
                tmp = ClickHouseUtils.createTempFile("chc", "data", true);
            } catch (IOException e) {
                throw new UncheckedIOException("Failed to create temp file", e);
            }
        }
        CompletableFuture<File> data = ClickHouseDataStreamFactory.getInstance().runBlockingTask(() -> {
            try {
                try (OutputStream out = new FileOutputStream(tmp)) {
                    pipe(in, out, bufferSize);
                }
                return tmp;
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        });
        try {
            return data.get(timeout, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        } catch (TimeoutException e) {
            throw new IllegalStateException(e);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof UncheckedIOException) {
                throw ((UncheckedIOException) cause);
            } else if (cause instanceof IOException) {
                throw new UncheckedIOException((IOException) cause);
            }
            throw new IllegalStateException(cause);
        }
    }

    /**
     * Non-null reusable byte buffer.
     */
    protected final ClickHouseByteBuffer byteBuffer;

    /**
     * Underlying pass-thru stream.
     */
    protected final ClickHousePassThruStream stream;

    /**
     * Optional post close action.
     */
    protected final Runnable postCloseAction;

    /**
     * User data shared between multiple calls.
     */
    protected final Map<String, Object> userData;

    protected volatile boolean closed;

    protected OutputStream copyTo;

    protected ClickHouseInputStream(ClickHousePassThruStream stream, OutputStream copyTo, Runnable postCloseAction) {
        this.byteBuffer = ClickHouseByteBuffer.newInstance();
        this.stream = stream != null ? stream : ClickHousePassThruStream.NULL;
        this.postCloseAction = postCloseAction;
        this.userData = new HashMap<>();
        this.closed = false;
        this.copyTo = copyTo;
    }

    protected void closeQuietly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureOpen() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets reference to current byte buffer.
     *
     * @return non-null byte buffer
     */
    protected abstract ClickHouseByteBuffer getBuffer();

    protected boolean reusableBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets reference to next byte buffer available for read. An empty byte buffer
     * will be returned ({@code nextBuffer().isEmpty() == true}), when it reaches
     * end of the input stream.
     *
     * @return non-null byte buffer
     */
    protected abstract ClickHouseByteBuffer nextBuffer() throws IOException;

    public ClickHouseFile getUnderlyingFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHousePassThruStream getUnderlyingStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasUnderlyingStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Object getUserData(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public final <T> T getUserData(String key, T defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Object removeUserData(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public final <T> T setUserData(String key, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Peeks one byte. It's similar as {@link #read()} except it never changes
     * cursor.
     *
     * @return the next byte of data, or -1 if the end of the stream is reached
     * @throws IOException when failed to read value from input stream or reached
     *                     end of the stream
     */
    public abstract int peek() throws IOException;

    public long pipe(ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public short readUnsignedByte() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer readBuffer(int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads byte buffer from the input stream until the first match of the
     * separator.
     *
     * @param separator non-empty separator
     * @return non-null byte buffer
     * @throws IOException when failed to read bytes from input stream or not able
     *                     to retrieve all bytes
     */
    public abstract ClickHouseByteBuffer readBufferUntil(byte[] separator) throws IOException;

    public boolean readBoolean() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads one single byte from the input stream. Unlike {@link #read()}, it will
     * throw {@link IOException} if the input stream has been closed. In general,
     * this method should be faster than {@link #read()}, especially when it's an
     * input stream backed by byte[] or {@link java.nio.ByteBuffer}.
     *
     * @return byte value if present
     * @throws IOException when failed to read value from input stream or reached
     *                     end of the stream
     */
    public abstract byte readByte() throws IOException;

    public byte[] readBytes(int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads bytes using custom reader. Stream will be closed automatically when it
     * reached end of stream. However, unlike {@link #readBuffer(int)}, this method
     * will never throw {@link EOFException}.
     *
     * @param reader non-null data reader
     * @return non-null byte buffer
     * @throws IOException when failed to read bytes from input stream, not able to
     *                     retrieve all bytes, or reached end of the stream
     */
    public abstract ClickHouseByteBuffer readCustom(ClickHouseDataUpdater reader) throws IOException;

    public String readString(Charset charset) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String readString(int byteLength, Charset charset) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String readAsciiString() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String readAsciiString(int byteLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String readUnicodeString() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String readUnicodeString(int byteLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int readVarInt() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long readVarLong() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void setCopyToTarget(OutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<ClickHouseByteBuffer> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
