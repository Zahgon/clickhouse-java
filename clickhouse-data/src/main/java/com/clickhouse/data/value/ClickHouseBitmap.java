package com.clickhouse.data.value;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;
import org.roaringbitmap.RoaringBitmap;
import org.roaringbitmap.buffer.ImmutableRoaringBitmap;
import org.roaringbitmap.buffer.MutableRoaringBitmap;
import org.roaringbitmap.longlong.Roaring64Bitmap;
import org.roaringbitmap.longlong.Roaring64NavigableMap;
import com.clickhouse.data.ClickHouseByteUtils;
import com.clickhouse.data.ClickHouseDataType;

public abstract class ClickHouseBitmap {

    private static final int[] EMPTY_INT_ARRAY = new int[0];

    private static final long[] EMPTY_LONG_ARRAY = new long[0];

    private static final ClickHouseBitmap EMPTY_INT8_BITMAP = wrap(ImmutableRoaringBitmap.bitmapOf(EMPTY_INT_ARRAY), ClickHouseDataType.Int8);

    private static final ClickHouseBitmap EMPTY_UINT8_BITMAP = wrap(ImmutableRoaringBitmap.bitmapOf(EMPTY_INT_ARRAY), ClickHouseDataType.UInt8);

    private static final ClickHouseBitmap EMPTY_INT16_BITMAP = wrap(ImmutableRoaringBitmap.bitmapOf(EMPTY_INT_ARRAY), ClickHouseDataType.Int16);

    private static final ClickHouseBitmap EMPTY_UINT16_BITMAP = wrap(ImmutableRoaringBitmap.bitmapOf(EMPTY_INT_ARRAY), ClickHouseDataType.UInt16);

    private static final ClickHouseBitmap EMPTY_INT32_BITMAP = wrap(ImmutableRoaringBitmap.bitmapOf(EMPTY_INT_ARRAY), ClickHouseDataType.Int32);

    private static final ClickHouseBitmap EMPTY_UINT32_BITMAP = wrap(ImmutableRoaringBitmap.bitmapOf(EMPTY_INT_ARRAY), ClickHouseDataType.UInt32);

    static class ClickHouseRoaringBitmap extends ClickHouseBitmap {

        private final RoaringBitmap rb;

        protected ClickHouseRoaringBitmap(RoaringBitmap bitmap, ClickHouseDataType innerType) {
            super(bitmap, innerType);
            this.rb = Objects.requireNonNull(bitmap);
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getCardinality() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ByteBuffer buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int serializedSizeInBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int[] toIntArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class ClickHouseImmutableRoaringBitmap extends ClickHouseBitmap {

        private final ImmutableRoaringBitmap rb;

        protected ClickHouseImmutableRoaringBitmap(ImmutableRoaringBitmap rb, ClickHouseDataType innerType) {
            super(rb, innerType);
            this.rb = Objects.requireNonNull(rb);
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getCardinality() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ByteBuffer buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int serializedSizeInBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int[] toIntArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class ClickHouseMutableRoaringBitmap extends ClickHouseBitmap {

        private final MutableRoaringBitmap rb;

        protected ClickHouseMutableRoaringBitmap(MutableRoaringBitmap bitmap, ClickHouseDataType innerType) {
            super(bitmap, innerType);
            this.rb = Objects.requireNonNull(bitmap);
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getCardinality() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ByteBuffer buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int serializedSizeInBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int[] toIntArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class ClickHouseRoaring64NavigableMap extends ClickHouseBitmap {

        private final Roaring64NavigableMap rb;

        protected ClickHouseRoaring64NavigableMap(Roaring64NavigableMap bitmap, ClickHouseDataType innerType) {
            super(bitmap, innerType);
            this.rb = Objects.requireNonNull(bitmap);
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getCardinality() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long getLongCardinality() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ByteBuffer buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int serializedSizeInBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long serializedSizeInBytesAsLong() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int[] toIntArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long[] toLongArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static ClickHouseBitmap empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmap empty(ClickHouseDataType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmap wrap(byte... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmap wrap(short... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmap wrap(int... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmap wrap(long... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmap wrap(Object bitmap, ClickHouseDataType innerType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmap deserialize(InputStream in, ClickHouseDataType innerType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmap deserialize(DataInputStream in, ClickHouseDataType innerType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseBitmap deserialize(byte[] bytes, ClickHouseDataType innerType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ByteBuffer newBuffer(int capacity) {
        ByteBuffer buffer = ByteBuffer.allocate(capacity);
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) {
            buffer = buffer.slice().order(ByteOrder.LITTLE_ENDIAN);
        }
        return buffer;
    }

    private static ByteBuffer flip(ByteBuffer buffer) {
        return (ByteBuffer) ((Buffer) buffer).flip();
    }

    private static int byteLength(ClickHouseDataType type) {
        int byteLen;
        switch(Objects.requireNonNull(type)) {
            case Int8:
            case UInt8:
            case Int16:
            case UInt16:
            case Int32:
            case UInt32:
            case Int64:
            case UInt64:
                byteLen = type.getByteLength();
                break;
            default:
                throw new IllegalArgumentException("Only native integer types are supported but we got: " + type.name());
        }
        return byteLen;
    }

    protected final ClickHouseDataType innerType;

    protected final int byteLen;

    protected final Object reference;

    protected ClickHouseBitmap(Object bitmap, ClickHouseDataType innerType) {
        this.innerType = innerType;
        this.byteLen = byteLength(innerType);
        this.reference = Objects.requireNonNull(bitmap);
    }

    public abstract boolean isEmpty();

    public abstract int getCardinality();

    public long getLongCardinality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void serialize(ByteBuffer buffer);

    public abstract int serializedSizeInBytes();

    public long serializedSizeInBytesAsLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract int[] toIntArray();

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] toLongArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteBuffer toByteBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] toBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toBitmapBuildExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object unwrap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
