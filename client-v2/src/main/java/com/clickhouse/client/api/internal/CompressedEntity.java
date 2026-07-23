package com.clickhouse.client.api.internal;

import org.apache.commons.compress.compressors.CompressorException;
import org.apache.commons.compress.compressors.CompressorStreamFactory;
import org.apache.hc.core5.function.Supplier;
import org.apache.hc.core5.http.Header;
import org.apache.hc.core5.http.HttpEntity;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Set;

public class CompressedEntity implements HttpEntity {

    private HttpEntity httpEntity;

    private final boolean isResponse;

    private final CompressorStreamFactory compressorStreamFactory;

    private final String compressionAlgo;

    CompressedEntity(HttpEntity httpEntity, boolean isResponse, CompressorStreamFactory compressorStreamFactory) {
        this.httpEntity = httpEntity;
        this.isResponse = isResponse;
        this.compressorStreamFactory = compressorStreamFactory;
        this.compressionAlgo = getCompressionAlgoName(httpEntity.getContentEncoding());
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

    private String getCompressionAlgoName(String contentEncoding) {
        String algo = contentEncoding;
        if (algo.equalsIgnoreCase("gzip")) {
            algo = CompressorStreamFactory.GZIP;
        } else if (algo.equalsIgnoreCase("lz4")) {
            algo = CompressorStreamFactory.LZ4_FRAMED;
        }
        return algo;
    }
}
