package com.clickhouse.client.api.internal;

import net.jpountz.lz4.LZ4Factory;
import org.apache.commons.compress.compressors.lz4.FramedLZ4CompressorInputStream;
import org.apache.commons.compress.compressors.lz4.FramedLZ4CompressorOutputStream;
import org.apache.hc.core5.function.Supplier;
import org.apache.hc.core5.http.Header;
import org.apache.hc.core5.http.HttpEntity;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Set;

class LZ4Entity implements HttpEntity {

    private final HttpEntity httpEntity;

    private final boolean useHttpCompression;

    private final int bufferSize;

    private final boolean isResponse;

    private boolean serverCompression;

    private boolean clientCompression;

    private LZ4Factory lz4Factory = null;

    LZ4Entity(HttpEntity httpEntity, boolean useHttpCompression, boolean serverCompression, boolean clientCompression, int bufferSize, boolean isResponse, LZ4Factory lz4Factory) {
        this.httpEntity = httpEntity;
        this.useHttpCompression = useHttpCompression;
        this.bufferSize = bufferSize;
        this.serverCompression = serverCompression;
        this.clientCompression = clientCompression;
        this.isResponse = isResponse;
        this.lz4Factory = lz4Factory;
    }

    @Override
    public boolean isRepeatable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream getContent() throws IOException, UnsupportedOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeTo(OutputStream outStream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isStreaming() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Supplier<List<? extends Header>> getTrailers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getContentLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getContentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getContentEncoding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isChunked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<String> getTrailerNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
