package com.clickhouse.client.api.internal;

import com.clickhouse.data.ClickHouseCityHash;
import net.jpountz.lz4.LZ4Compressor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

public class ClickHouseLZ4OutputStream extends OutputStream {

    private static Logger LOG = LoggerFactory.getLogger(ClickHouseLZ4OutputStream.class);

    // 64K is most optimal for LZ4 compression
    public static final int UNCOMPRESSED_BUFF_SIZE = 64 * 1024;

    private final ByteBuffer inBuffer;

    private final OutputStream out;

    private final LZ4Compressor compressor;

    private byte[] tmpBuffer = new byte[1];

    private final ByteBuffer compressedBuffer;

    // 9 bytes for header, 6 bytes for checksum
    private static int HEADER_LEN = 15;

    public ClickHouseLZ4OutputStream(OutputStream out, LZ4Compressor compressor, int bufferSize) {
        super();
        LOG.debug("Using compressor {}", compressor);
        this.inBuffer = ByteBuffer.allocate(bufferSize);
        this.out = out;
        this.compressor = compressor;
        this.compressedBuffer = ByteBuffer.allocate(compressor.maxCompressedLength(inBuffer.capacity()) + HEADER_LEN);
    }

    @Override
    public void write(int b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(byte[] b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flush() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void setInt64(byte[] bytes, int offset, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
