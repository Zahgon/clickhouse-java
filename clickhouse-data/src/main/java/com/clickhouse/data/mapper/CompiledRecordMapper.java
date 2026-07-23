package com.clickhouse.data.mapper;

import java.lang.reflect.Constructor;
import java.util.Collections;
import java.util.List;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataConfig;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.ClickHouseRecordMapper;
import com.clickhouse.data.ClickHouseValue;

@Deprecated
public class CompiledRecordMapper extends AbstractRecordMapper {

    private final Constructor<?> constructor;

    private final PropertyInfo[] properties;

    private CompiledRecordMapper(Class<?> objClass, Constructor<?> constructor, List<ClickHouseColumn> columns) {
        super(objClass);
        this.constructor = constructor;
        if (columns == null || columns.isEmpty()) {
            this.properties = new PropertyInfo[0];
        } else {
            this.properties = getProperties(objClass, columns);
        }
    }

    protected CompiledRecordMapper(Class<?> objClass) {
        this(objClass, getDefaultConstructor(objClass), Collections.emptyList());
    }

    @Override
    public ClickHouseRecordMapper get(ClickHouseDataConfig config, List<ClickHouseColumn> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T mapTo(ClickHouseRecord r, Class<T> objClass, T obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
