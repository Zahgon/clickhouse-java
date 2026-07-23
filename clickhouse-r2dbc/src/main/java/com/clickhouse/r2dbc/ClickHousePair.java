package com.clickhouse.r2dbc;

import java.io.Serializable;
import java.util.Map.Entry;

/**
 * Immutable pair with two values: left and right.
 */
public class ClickHousePair<L, R> implements Entry<L, R>, Serializable {

    public static final ClickHousePair<?, ?> EMPTY = new ClickHousePair<>(null, null);

    @SuppressWarnings("unchecked")
    public static final <L, R> ClickHousePair<L, R> of(L left, R right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final L left;

    private final R right;

    public L getLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R getRight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHousePair(L left, R right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public L getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public R getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public R setValue(R value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
