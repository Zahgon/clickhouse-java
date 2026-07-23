package com.clickhouse.data.value;

import java.util.Locale;

/**
 * A wrapper class for unsigned {@code byte}.
 */
@Deprecated
public final class UnsignedByte extends Number implements Comparable<UnsignedByte> {

    public static final int BYTES = Byte.BYTES;

    public static final UnsignedByte ZERO;

    public static final UnsignedByte ONE;

    public static final UnsignedByte MIN_VALUE;

    public static final UnsignedByte MAX_VALUE;

    private static final int OFFSET = 0 - Byte.MIN_VALUE;

    private static final UnsignedByte[] CACHE = new UnsignedByte[OFFSET + Byte.MAX_VALUE + 1];

    static {
        for (int i = 0; i < CACHE.length; i++) {
            CACHE[i] = new UnsignedByte((byte) (i - OFFSET));
        }
        ZERO = CACHE[OFFSET];
        ONE = CACHE[OFFSET + 1];
        MIN_VALUE = ZERO;
        MAX_VALUE = CACHE[OFFSET - 1];
    }

    public static String toString(byte b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnsignedByte valueOf(byte b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnsignedByte valueOf(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnsignedByte valueOf(String s, int radix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final byte value;

    private UnsignedByte(byte value) {
        this.value = value;
    }

    public UnsignedByte add(UnsignedByte val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedByte subtract(UnsignedByte val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedByte multiply(UnsignedByte val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedByte divide(UnsignedByte val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedByte remainder(UnsignedByte val) {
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
    public int compareTo(UnsignedByte o) {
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
