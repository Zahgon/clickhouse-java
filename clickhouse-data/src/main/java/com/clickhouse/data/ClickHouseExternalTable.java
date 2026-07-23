package com.clickhouse.data;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * "Attached" temporary table.
 */
@Deprecated
public class ClickHouseExternalTable implements Serializable {

    public static class Builder {

        private String name;

        private ClickHouseDeferredValue<InputStream> content;

        private ClickHouseCompression compression;

        private int compressionLevel;

        private ClickHouseFormat format;

        private List<ClickHouseColumn> columns;

        private boolean asTempTable;

        protected Builder() {
            columns = new LinkedList<>();
            compressionLevel = ClickHouseDataConfig.DEFAULT_WRITE_COMPRESS_LEVEL;
        }

        public Builder name(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder compression(ClickHouseCompression compression) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder compression(ClickHouseCompression compression, int compressionLevel) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder content(ClickHousePassThruStream stream) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder content(InputStream content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder content(ClickHouseInputStream input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder content(ClickHouseDeferredValue<InputStream> content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder content(String file) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder format(String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder format(ClickHouseFormat format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addColumn(String name, String type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder removeColumn(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder removeColumn(ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder columns(String columns) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder columns(Collection<ClickHouseColumn> columns) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder asTempTable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder asExternalTable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ClickHouseExternalTable build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long serialVersionUID = -5395148151046691946L;

    public static final String TYPE_NAME = "ExternalTable";

    private final String name;

    private final ClickHouseDeferredValue<InputStream> content;

    private final ClickHouseCompression compression;

    private final int compressionLevel;

    private final ClickHouseFormat format;

    private final List<ClickHouseColumn> columns;

    private final boolean asTempTable;

    private final String structure;

    protected ClickHouseExternalTable(String name, ClickHouseDeferredValue<InputStream> content, ClickHouseCompression compression, int compressionLevel, ClickHouseFormat format, Collection<ClickHouseColumn> columns, boolean asTempTable) {
        this.name = name == null ? "" : name.trim();
        if (compression == null) {
            compression = ClickHouseCompression.fromFileName(this.name);
            this.compression = compression == null ? ClickHouseCompression.NONE : compression;
        } else {
            this.compression = compression;
        }
        this.compressionLevel = compressionLevel;
        this.format = format == null ? ClickHouseFormat.TabSeparated : format;
        if (content == null) {
            throw new IllegalArgumentException("Non-null content is required");
        }
        this.content = compression == ClickHouseCompression.NONE ? content : // unfortunately ClickHouse does not support compressed external data
        ClickHouseDeferredValue.of(() -> ClickHouseInputStream.of(content.get(), ClickHouseDataConfig.getDefaultReadBufferSize(), this.compression, this.compressionLevel, null));
        int size = columns == null ? 0 : columns.size();
        if (size == 0) {
            this.columns = Collections.emptyList();
            this.structure = "";
        } else {
            StringBuilder builder = new StringBuilder();
            List<ClickHouseColumn> list = new ArrayList<>(size);
            for (ClickHouseColumn c : columns) {
                list.add(c);
                builder.append(c.getColumnName()).append(' ').append(c.getOriginalTypeName()).append(',');
            }
            this.columns = Collections.unmodifiableList(list);
            this.structure = builder.deleteCharAt(builder.length() - 1).toString();
        }
        this.asTempTable = asTempTable;
    }

    public boolean hasName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InputStream getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseCompression getCompression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCompressionLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseFormat getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ClickHouseColumn> getColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTempTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStructure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
