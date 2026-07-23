package com.clickhouse.client.api.query;

import com.clickhouse.client.api.data_formats.ClickHouseBinaryFormatReader;
import com.clickhouse.client.api.data_formats.internal.BinaryReaderBackedRecord;
import com.clickhouse.client.api.metadata.TableSchema;
import com.clickhouse.client.api.metrics.OperationMetrics;
import com.clickhouse.client.api.metrics.ServerMetrics;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class Records implements Iterable<GenericRecord>, AutoCloseable {

    private final QueryResponse response;

    private final ClickHouseBinaryFormatReader reader;

    private boolean empty;

    private Iterator<GenericRecord> iterator;

    public Records(QueryResponse response, ClickHouseBinaryFormatReader reader) {
        this.response = response;
        this.reader = reader;
        this.empty = !reader.hasNext();
    }

    @Override
    public Iterator<GenericRecord> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator<GenericRecord> spliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableSchema getSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Stream<GenericRecord> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OperationMetrics getMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getReadRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getReadBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getWrittenRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getWrittenBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getServerTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getResultRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getQueryId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
