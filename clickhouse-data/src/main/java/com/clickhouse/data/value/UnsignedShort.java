package com.clickhouse.data.value;

import java.util.Locale;

/**
 * A wrapper class for unsigned {@code short}.
 */
@Deprecated
public final class UnsignedShort extends Number implements Comparable<UnsignedShort> {

    public static final int BYTES = Short.BYTES;

    public static final UnsignedShort ZERO = new UnsignedShort((short) 0);

    public static final UnsignedShort ONE = new UnsignedShort((short) 1);

    public static final UnsignedShort MIN_VALUE = ZERO;

    public static final UnsignedShort MAX_VALUE = new UnsignedShort((short) -1);

    public static String toString(short s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnsignedShort valueOf(short s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnsignedShort valueOf(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnsignedShort valueOf(String s, int radix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final short value;

    private UnsignedShort(short value) {
        this.value = value;
    }

    public UnsignedShort add(UnsignedShort val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedShort subtract(UnsignedShort val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedShort multiply(UnsignedShort val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedShort divide(UnsignedShort val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedShort remainder(UnsignedShort val) {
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
    public int compareTo(UnsignedShort o) {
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
