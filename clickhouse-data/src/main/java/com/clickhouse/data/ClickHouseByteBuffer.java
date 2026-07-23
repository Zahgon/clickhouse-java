package com.clickhouse.data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/**
 * This class represents a slice of a byte array. It holds a reference to a byte
 * array, and it uses {@link #position()} and {@link #length()} to define the
 * slice. You may think of it as a lite version of {@link java.nio.ByteBuffer}.
 */
@Deprecated
public final class ClickHouseByteBuffer implements Serializable {

    private static final long serialVersionUID = -8178041799873465082L;

    /**
     * Empty byte array.
     */
    public static final byte[] EMPTY_BYTES = new byte[0];

    /**
     * Empty and read-only byte buffer.
     */
    public static final ByteBuffer EMPTY_BUFFER = ByteBuffer.wrap(EMPTY_BYTES).asReadOnlyBuffer();

    public static ClickHouseByteBuffer newInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteBuffer of(ByteBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteBuffer of(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteBuffer of(byte[] bytes, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseByteBuffer of(List<byte[]> list, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void validate(byte[] bytes, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected byte[] array;

    protected int position;

    protected int length;

    /**
     * Default constructor.
     *
     * @param bytes  non-null byte array
     * @param offset start position
     * @param length length of bytes
     */
    protected ClickHouseByteBuffer(byte[] bytes, int offset, int length) {
        this.array = bytes;
        this.position = offset;
        this.length = length;
    }

    public BigInteger asBigInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigDecimal asBigDecimal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigDecimal asBigDecimal(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean asBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean[] asBooleanArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double asDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[] asDoubleArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalDate asDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalDateTime asDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalDateTime asDateTime(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float asFloat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float[] asFloatArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigInteger asUnsignedBigInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigInteger getBigInteger(int offset, int byteLength, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getBoolean(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDouble(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float getFloat(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getInteger(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLong(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public short getShort(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getUnsignedInteger(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigInteger getUnsignedLong(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getUnsignedShort(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigInteger[] asBigIntegerArray(int byteLength, boolean unsigned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int asInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long asLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public short asShort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] asIntegerArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] asLongArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public short[] asShortArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long asUnsignedInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigInteger asUnsignedLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int asUnsignedShort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] asUnsignedIntegerArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] asUnsignedShortArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UUID asUuid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UUID getUuid(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String asAsciiString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String asString(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String asUnicodeString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer compact() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCompact() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean match(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer reverse(int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer slice(int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer update(ByteBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer update(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer update(byte[] bytes, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer update(List<byte[]> list, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] array() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer copy(boolean deep) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte firstByte() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte getByte(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte lastByte() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int position() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer position(int newPosition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int limit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseByteBuffer setLength(int newLength) {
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
}
