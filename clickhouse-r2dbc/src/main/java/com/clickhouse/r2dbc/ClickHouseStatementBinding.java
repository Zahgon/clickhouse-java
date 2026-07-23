package com.clickhouse.r2dbc;

import java.util.ArrayList;
import java.util.List;

class ClickHouseStatementBinding {

    public static final String NOT_ALL_PARAMETERS_ARE_SET = "Not all parameters are set.";

    List<Binding> bindingList;

    Binding current;

    int size;

    ClickHouseStatementBinding(int size) {
        this.size = size;
        current = new Binding(size);
        bindingList = new ArrayList<>();
    }

    void addBinding(int index, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void add() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<Binding> getBoundList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Binding {

        Object[] values;

        private Binding(int size) {
            values = new Object[size];
        }

        private void setParam(int index, Object value) {
            values[index] = value;
        }

        private boolean isCompleted() {
            for (Object value : values) {
                if (value == null)
                    throw new IllegalStateException(NOT_ALL_PARAMETERS_ARE_SET);
            }
            return true;
        }
    }
}
