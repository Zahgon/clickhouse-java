package com.clickhouse.client;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UncheckedIOException;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.TimeZone;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataConfig;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseRecord;

/**
 * This encapsulates a server reponse. Depending on concrete implementation, it
 * could be either an in-memory list or a wrapped input stream with
 * {@link com.clickhouse.data.ClickHouseDataProcessor} attached for
 * deserialization. To get data returned from server, depending on actual needs,
 * you have 3 options:
 *
 * <ul>
 * <li>use {@link #records()} or {@link #stream()} to get deserialized
 * {@link ClickHouseRecord} one at a time</li>
 * <li>use {@link #firstRecord()} if you're certain that all you need is the
 * first {@link ClickHouseRecord}</li>
 * <li>use {@link #getInputStream()} or {@link #pipe(OutputStream, int)} if you
 * prefer to handle stream instead of deserialized data</li>
 * </ul>
 */
@Deprecated
public interface ClickHouseResponse extends AutoCloseable, Serializable {

    /**
     * Empty response that can never be closed.
     */
    ClickHouseResponse EMPTY = new ClickHouseResponse() {

        @Override
        public List<ClickHouseColumn> getColumns() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseResponseSummary getSummary() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseInputStream getInputStream() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Iterable<ClickHouseRecord> records() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <T> Iterable<T> records(Class<T> objClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isClosed() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public TimeZone getTimeZone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    /**
     * Gets list of columns.
     *
     * @return non-null list of column
     */
    List<ClickHouseColumn> getColumns();

    /**
     * Gets summary of this response. Keep in mind that the summary may change over
     * time until response is closed.
     *
     * @return non-null summary of this response
     */
    ClickHouseResponseSummary getSummary();

    /**
     * Gets input stream of the response. In general, this is the most
     * memory-efficient way for streaming data from server to client. However, this
     * also means additional work is required for deserialization, especially when
     * using a binary format.
     *
     * @return non-null input stream for getting raw data returned from server
     */
    ClickHouseInputStream getInputStream();

    default TimeZone getTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseRecord firstRecord() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> T firstRecord(Class<T> objClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an iterable collection of records which can be walked through in a
     * foreach loop. Please pay attention that: 1) {@link UncheckedIOException}
     * might be thrown when iterating through the collection; and 2) it's not
     * supposed to be called for more than once.
     *
     * @return non-null iterable collection
     * @throws UncheckedIOException when failed to read data(e.g. deserialization)
     */
    Iterable<ClickHouseRecord> records();

    /**
     * Returns an iterable collection of mapped objects which can be walked through
     * in a foreach loop. When {@code objClass} is null or {@link ClickHouseRecord},
     * it's same as calling {@link #records()}.
     *
     * @param <T>      type of the mapped object
     * @param objClass non-null class of the mapped object
     * @return non-null iterable collection
     * @throws UncheckedIOException when failed to read data(e.g. deserialization)
     */
    <T> Iterable<T> records(Class<T> objClass);

    default void pipe(OutputStream output, int bufferSize) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Stream<ClickHouseRecord> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> Stream<T> stream(Class<T> objClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void close();

    /**
     * Checks whether the response has been closed or not.
     *
     * @return true if the response has been closed; false otherwise
     */
    boolean isClosed();
}
