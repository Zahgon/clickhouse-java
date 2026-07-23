package com.clickhouse.data;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * This defines a record returned from ClickHouse server. Usually it's a row but
 * sometimes it could a (nested) column, a (semi-)structured object, or even the
 * whole data set.
 */
@Deprecated
public interface ClickHouseRecord extends Iterable<ClickHouseValue>, Serializable {

    /**
     * Empty record.
     */
    static final ClickHouseRecord EMPTY = new ClickHouseRecord() {

        @Override
        public ClickHouseRecord copy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseValue getValue(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseValue getValue(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    /**
     * Creates a new record by copying values from current one.
     *
     * @return a new record
     */
    ClickHouseRecord copy();

    /**
     * Gets deserialized value wrapped in an object using column index. Please avoid
     * to cache the wrapper object, as it's reused among records for memory
     * efficiency when {@link ClickHouseDataConfig#isReuseValueWrapper()} returns
     * {@code true}, which is the default value. So instead of
     * {@code map.put("my_value", record.getValue(0))}, try something like
     * {@code map.put("my_value", record.getValue(0).asString())}.
     *
     * @param index zero-based index of the column
     * @return non-null wrapped value
     */
    ClickHouseValue getValue(int index);

    /**
     * Gets deserialized value wrapped in an object using case-insensitive column
     * name, which usually is slower than {@link #getValue(int)}. Please avoid to
     * cache the wrapper object, as it's reused among records for memory efficiency
     * when {@link ClickHouseDataConfig#isReuseValueWrapper()} returns {@code true},
     * which is the default value. So instead of
     * {@code map.put("my_value", record.getValue("my_column"))}, try something like
     * {@code map.put("my_value", record.getValue("my_column").asString())}.
     *
     * @param name case-insensitive name of the column
     * @return non-null wrapped value
     */
    ClickHouseValue getValue(String name);

    @Override
    default Iterator<ClickHouseValue> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets size of the record.
     *
     * @return size of the record
     */
    int size();
}
