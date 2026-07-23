package com.clickhouse.data.value;

/**
 * A wrapper class for unsigned {@code int}.
 */
@Deprecated
public final class UnsignedInteger extends Number implements Comparable<UnsignedInteger> {

    public static final int BYTES = Integer.BYTES;

    public static final UnsignedInteger ZERO = new UnsignedInteger(0);

    public static final UnsignedInteger ONE = new UnsignedInteger(1);

    public static final UnsignedInteger TWO = new UnsignedInteger(2);

    public static final UnsignedInteger TEN = new UnsignedInteger(10);

    public static final UnsignedInteger MIN_VALUE = ZERO;

    public static final UnsignedInteger MAX_VALUE = new UnsignedInteger(-1);

    public static UnsignedInteger valueOf(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnsignedInteger valueOf(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnsignedInteger valueOf(String s, int radix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final int value;

    private UnsignedInteger(int value) {
        this.value = value;
    }

    public UnsignedInteger add(UnsignedInteger val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedInteger subtract(UnsignedInteger val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedInteger multiply(UnsignedInteger val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedInteger divide(UnsignedInteger val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedInteger remainder(UnsignedInteger val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int intValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long longValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float floatValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double doubleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(UnsignedInteger o) {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString(int radix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
