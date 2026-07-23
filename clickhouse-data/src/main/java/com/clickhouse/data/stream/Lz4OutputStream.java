package com.clickhouse.data.stream;

import java.io.IOException;
import java.io.OutputStream;
import com.clickhouse.data.ClickHouseByteUtils;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseCityHash;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHousePassThruStream;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;
import net.jpountz.lz4.LZ4Compressor;
import net.jpountz.lz4.LZ4Factory;

@Deprecated
public class Lz4OutputStream extends AbstractByteArrayOutputStream {

    private static final LZ4Factory factory = LZ4Factory.fastestInstance();

    private static final Logger log = LoggerFactory.getLogger(Lz4OutputStream.class);

    private final OutputStream output;

    private final LZ4Compressor compressor;

    private final byte[] compressedBlock;

    @Override
    protected void flushBuffer() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void flushBuffer(byte[] bytes, int offset, int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Lz4OutputStream(OutputStream out, int maxCompressBlockSize, Runnable postCloseAction) {
        this(null, out, -1, maxCompressBlockSize, postCloseAction);
    }

    public Lz4OutputStream(OutputStream out, int compressLevel, int maxCompressBlockSize, Runnable postCloseAction) {
        this(null, out, compressLevel, maxCompressBlockSize, postCloseAction);
    }

    public Lz4OutputStream(ClickHousePassThruStream stream, OutputStream out, int compressLevel, int maxCompressBlockSize, Runnable postCloseAction) {
        super(stream, maxCompressBlockSize, postCloseAction);
        output = ClickHouseChecker.nonNull(out, ClickHouseOutputStream.TYPE_NAME);
        if (compressLevel < 0) {
            compressor = factory.fastCompressor();
        } else {
            compressor = factory.highCompressor(compressLevel);
        }
        // reserve the first 9 bytes for calculating checksum
        compressedBlock = new byte[compressor.maxCompressedLength(maxCompressBlockSize) + 15];
    }

    @Override
    public void flush() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
