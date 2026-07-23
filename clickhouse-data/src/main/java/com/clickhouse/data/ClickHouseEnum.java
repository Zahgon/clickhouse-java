package com.clickhouse.data;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class ClickHouseEnum implements Serializable {

    private static final long serialVersionUID = -978231193821209918L;

    public static final ClickHouseEnum EMPTY = new ClickHouseEnum(Collections.emptyList());

    public static ClickHouseEnum of(Class<? extends Enum> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final int size;

    private final String[] names;

    private final int[] values;

    protected ClickHouseEnum(Collection<String> params) {
        size = params.size();
        names = new String[size];
        values = new int[size];
        int i = 0;
        for (String p : params) {
            int index = p.lastIndexOf('=');
            if (index > 0) {
                names[i] = ClickHouseUtils.unescape(p.substring(0, index));
                values[i] = Integer.parseInt(p.substring(index + 1));
            } else {
                throw new IllegalArgumentException("Invalid enum entry: " + p);
            }
            i++;
        }
    }

    public ClickHouseEnum(String[] names, int[] values) {
        if (names == null || values == null) {
            throw new IllegalArgumentException("Non-null names and values are required");
        } else if (names.length != values.length) {
            throw new IllegalArgumentException("Names and values should have same length");
        }
        this.size = names.length;
        this.names = names;
        this.values = values;
    }

    public String validate(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int validate(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String name(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String nameNullable(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int value(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toSqlException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
