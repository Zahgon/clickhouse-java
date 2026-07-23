package com.clickhouse.data;

import java.util.Locale;

/**
 * Supported compression algoritms.
 */
@Deprecated
public enum ClickHouseCompression {

    NONE("", "", ""),
    BROTLI("application/x-brotli", "br", "br"),
    BZ2("application/x-bzip2", "bz2", "bz2"),
    DEFLATE("application/deflate", "deflate", "zz"),
    GZIP("application/gzip", "gzip", "gz"),
    LZ4("application/x-lz4", "lz4", "lz4"),
    SNAPPY("application/x-snappy", "snappy", "sz"),
    XZ("application/x-xz", "xz", "xz"),
    ZSTD("application/zstd", "zstd", "zst");

    private String mimeType;

    private String encoding;

    private String fileExt;

    private String fileExtWithDot;

    // and maybe magic bytes?
    ClickHouseCompression(String mimeType, String encoding, String fileExt) {
        this.mimeType = mimeType;
        this.encoding = encoding;
        this.fileExt = fileExt;
        this.fileExtWithDot = ".".concat(fileExt);
    }

    public String mimeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String encoding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String fileExtension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String fileExtension(boolean withDot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseCompression fromMimeType(String mimeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseCompression fromEncoding(String encoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseCompression fromFileName(String file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
