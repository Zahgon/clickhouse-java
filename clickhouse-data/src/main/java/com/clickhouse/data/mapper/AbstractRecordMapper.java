package com.clickhouse.data.mapper;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataConfig;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.ClickHouseRecordMapper;
import com.clickhouse.data.ClickHouseUtils;

@Deprecated
public abstract class AbstractRecordMapper implements ClickHouseRecordMapper, WrappedMapper {

    static final class PropertyInfo {

        final int index;

        final ClickHouseColumn column;

        final Method setter;

        PropertyInfo(int index, ClickHouseColumn column, Method setter) {
            this.index = index;
            this.column = column;
            this.setter = setter;
        }
    }

    static final Constructor<?> getDefaultConstructor(Class<?> objClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final Method[] getSetterMethods(Class<?> objClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final PropertyInfo[] getProperties(Class<?> objClass, List<ClickHouseColumn> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final Object newInstance(Constructor<?> constructor, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final Class<?> clazz;

    protected AbstractRecordMapper(Class<?> objClass) {
        this.clazz = objClass;
    }

    protected void check(ClickHouseRecord r, Class<?> objClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseRecordMapper get(ClickHouseDataConfig config, List<ClickHouseColumn> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
