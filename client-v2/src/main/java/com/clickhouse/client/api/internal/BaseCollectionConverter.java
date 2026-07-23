package com.clickhouse.client.api.internal;

import com.clickhouse.client.api.ClickHouseException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public abstract class BaseCollectionConverter<ACC, LIST> {

    public static final String ARRAY_START = "[";

    public static final String ARRAY_END = "]";

    private final String itemDelimiter;

    protected BaseCollectionConverter(String itemDelimiter) {
        this.itemDelimiter = itemDelimiter;
    }

    protected abstract void setAccumulator(ACC acc);

    protected abstract void append(String str);

    protected abstract String buildString();

    protected abstract void onStart(ListConversionState<LIST> state);

    protected abstract void onEnd(ListConversionState<LIST> state);

    protected abstract void onItem(Object item, ListConversionState<LIST> state);

    protected abstract String onEmptyCollection();

    protected abstract boolean isEmpty(LIST list);

    protected abstract boolean isSubList(Object list);

    protected abstract int listSize(LIST list);

    protected abstract Object getNext(ListConversionState<LIST> state);

    public final String convert(LIST value, ACC acc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class ListConversionState<LIST> {

        final LIST list;

        int position;

        int size;

        private ListConversionState(LIST list, int size) {
            this.list = list;
            this.position = 0;
            this.size = size;
        }

        public LIST getList() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getPosition() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void incPos() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isFirst() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public abstract static class BaseArrayWriter extends BaseCollectionWriter<Object> {

        protected BaseArrayWriter() {
            super(", ");
        }

        @Override
        protected boolean isEmpty(Object objects) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected boolean isSubList(Object list) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected int listSize(Object objects) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Object getNext(ListConversionState<Object> state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public abstract static class BaseListWriter extends BaseCollectionWriter<List<?>> {

        protected BaseListWriter() {
            super(", ");
        }

        @Override
        protected boolean isEmpty(List<?> objects) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected boolean isSubList(Object list) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected int listSize(List<?> objects) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Object getNext(ListConversionState<List<?>> state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public abstract static class BaseCollectionWriter<T> extends BaseCollectionConverter<Appendable, T> {

        protected Appendable appendable;

        protected BaseCollectionWriter(String itemDelimiter) {
            super(itemDelimiter);
        }

        @Override
        protected void setAccumulator(Appendable appendable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void append(String str) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected String buildString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void onStart(ListConversionState<T> state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void onEnd(ListConversionState<T> state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected String onEmptyCollection() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
