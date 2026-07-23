package com.clickhouse.data.value;

import java.math.BigInteger;

/**
 * A wrapper class for unsigned {@code long}.
 */
@Deprecated
public final class UnsignedLong extends Number implements Comparable<UnsignedLong> {

    public static final BigInteger MASK = BigInteger.ONE.shiftLeft(Long.SIZE).subtract(BigInteger.ONE);

    public static final int BYTES = Long.BYTES;

    public static final UnsignedLong ZERO = new UnsignedLong(0L);

    public static final UnsignedLong ONE = new UnsignedLong(1L);

    public static final UnsignedLong TWO = new UnsignedLong(2L);

    public static final UnsignedLong TEN = new UnsignedLong(10L);

    public static final UnsignedLong MIN_VALUE = ZERO;

    public static final UnsignedLong MAX_VALUE = new UnsignedLong(-1L);

    public static UnsignedLong valueOf(long l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnsignedLong valueOf(BigInteger val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnsignedLong valueOf(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnsignedLong valueOf(String s, int radix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final long value;

    private UnsignedLong(long value) {
        this.value = value;
    }

    public UnsignedLong add(UnsignedLong val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedLong subtract(UnsignedLong val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedLong multiply(UnsignedLong val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedLong divide(UnsignedLong val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnsignedLong remainder(UnsignedLong val) {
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

    public BigInteger bigIntegerValue() {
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
    public int compareTo(UnsignedLong o) {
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
