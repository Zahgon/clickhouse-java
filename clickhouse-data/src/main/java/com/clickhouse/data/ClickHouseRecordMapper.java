package com.clickhouse.data;

import java.util.Iterator;
import java.util.List;
import com.clickhouse.data.mapper.IterableRecordWrapper;
import com.clickhouse.data.mapper.RecordMapperFactory;

/**
 * Functional interface for mapping {@link ClickHouseRecord} to customized
 * object.
 */
@Deprecated
@FunctionalInterface
public interface ClickHouseRecordMapper {

    static <T> Iterator<T> wrap(ClickHouseDataConfig config, List<ClickHouseColumn> columns, Iterator<ClickHouseRecord> records, Class<T> objClass, T template) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseRecordMapper of(ClickHouseDataConfig config, List<ClickHouseColumn> columns, Class<?> objClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> T mapTo(ClickHouseRecord r, Class<T> objClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Maps a record to a user-defined object.
     *
     * @param <T>      type of the user-defined object
     * @param r        non-null record
     * @param objClass non-null class of the user-defined object
     * @param obj      reusable object instance to set values
     * @return non-null user-defined object, either new instance of
     *         {@code objClass}, or same as the given {@code obj} when it's not null
     */
    <T> T mapTo(ClickHouseRecord r, Class<T> objClass, T obj);
}
