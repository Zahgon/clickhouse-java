package com.clickhouse.data.format;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import com.clickhouse.data.ClickHouseArraySequence;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataConfig;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.ClickHouseDeserializer;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHouseSerializer;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;
import com.clickhouse.data.value.ClickHouseIntegerValue;
import com.clickhouse.data.value.ClickHouseLongValue;
import com.clickhouse.data.value.ClickHouseShortValue;

@Deprecated
public interface BinaryDataProcessor {

    static class ArrayDeserializer extends ClickHouseDeserializer.CompositeDeserializer {

        private final long length;

        private final int nestedLevel;

        private final Class<?> valClass;

        private final ClickHouseValue valValue;

        public ArrayDeserializer(ClickHouseDataConfig config, ClickHouseColumn column, boolean varLength, ClickHouseDeserializer... deserializers) {
            this(config, column, varLength ? -1L : -2L, deserializers);
        }

        public ArrayDeserializer(ClickHouseDataConfig config, ClickHouseColumn column, long length, ClickHouseDeserializer... deserializers) {
            super(deserializers);
            this.length = length;
            ClickHouseColumn baseColumn = column.getArrayBaseColumn();
            nestedLevel = column.getArrayNestedLevel();
            valClass = baseColumn.getObjectClassForArray(config);
            valValue = column.getNestedColumns().get(0).newValue(config);
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class ArraySerializer extends ClickHouseSerializer.CompositeSerializer {

        private final long length;

        private final ClickHouseValue valValue;

        public ArraySerializer(ClickHouseDataConfig config, ClickHouseColumn column, boolean varLength, ClickHouseSerializer... serializers) {
            this(config, column, varLength ? -1L : -2L, serializers);
        }

        public ArraySerializer(ClickHouseDataConfig config, ClickHouseColumn column, long length, ClickHouseSerializer... serializers) {
            super(serializers);
            this.length = length;
            valValue = column.getNestedColumns().get(0).newValue(config);
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class NullableDeserializer implements ClickHouseDeserializer {

        private final ClickHouseDeserializer deserializer;

        public NullableDeserializer(ClickHouseDeserializer deserializer) {
            this.deserializer = ClickHouseChecker.nonNull(deserializer, ClickHouseDeserializer.TYPE_NAME);
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class NullableSerializer implements ClickHouseSerializer {

        private final ClickHouseSerializer serializer;

        public NullableSerializer(ClickHouseSerializer serializer) {
            this.serializer = ClickHouseChecker.nonNull(serializer, ClickHouseSerializer.TYPE_NAME);
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DateSerDe implements ClickHouseDeserializer, ClickHouseSerializer {

        private static final Map<TimeZone, DateSerDe> cache = new ConcurrentHashMap<>();

        public static final DateSerDe of(ClickHouseDataConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected final ZoneId zoneId;

        public DateSerDe(TimeZone tz) {
            this.zoneId = tz != null ? tz.toZoneId() : ClickHouseValues.SYS_ZONE;
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Date32SerDe implements ClickHouseDeserializer, ClickHouseSerializer {

        private static final Map<TimeZone, Date32SerDe> cache = new ConcurrentHashMap<>();

        public static final Date32SerDe of(ClickHouseDataConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected final ZoneId zoneId;

        public Date32SerDe(TimeZone tz) {
            this.zoneId = tz != null ? tz.toZoneId() : ClickHouseValues.SYS_ZONE;
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DateTime32SerDe implements ClickHouseDeserializer, ClickHouseSerializer {

        private static final Map<TimeZone, DateTime32SerDe> cache = new ConcurrentHashMap<>();

        public static final DateTime32SerDe of(ClickHouseDataConfig config, ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected final ZoneId zoneId;

        public DateTime32SerDe(TimeZone tz) {
            this.zoneId = tz != null ? tz.toZoneId() : ClickHouseValues.UTC_ZONE;
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DateTime64SerDe implements ClickHouseDeserializer, ClickHouseSerializer {

        private static final int[] BASES = new int[] { 1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000 };

        // use combined key for all timezones?
        private static final Map<Integer, DateTime64SerDe> cache = new ConcurrentHashMap<>();

        public static final DateTime64SerDe of(ClickHouseDataConfig config, ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private final ZoneId zoneId;

        private final int scale;

        public DateTime64SerDe(int scale, TimeZone tz) {
            this.scale = ClickHouseChecker.between(scale, ClickHouseValues.PARAM_SCALE, 0, 9);
            this.zoneId = tz != null ? tz.toZoneId() : ClickHouseValues.UTC_ZONE;
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DecimalSerDe implements ClickHouseDeserializer, ClickHouseSerializer {

        protected final int scale;

        public static DecimalSerDe of(ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static DecimalSerDe of(int precision, int scale) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DecimalSerDe(int scale) {
            this.scale = scale;
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Decimal32SerDe extends DecimalSerDe {

        private static final Map<Integer, DecimalSerDe> cache = new ConcurrentHashMap<>();

        public static final DecimalSerDe of(ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Decimal32SerDe(int scale) {
            super(ClickHouseChecker.between(scale, ClickHouseValues.PARAM_SCALE, 0, ClickHouseDataType.Decimal32.getMaxScale()));
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Decimal64SerDe extends DecimalSerDe {

        private static final Map<Integer, DecimalSerDe> cache = new ConcurrentHashMap<>();

        public static final DecimalSerDe of(ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Decimal64SerDe(ClickHouseColumn column) {
            this(ClickHouseChecker.nonNull(column, ClickHouseColumn.TYPE_NAME).getScale());
        }

        public Decimal64SerDe(int scale) {
            super(ClickHouseChecker.between(scale, ClickHouseValues.PARAM_SCALE, 0, ClickHouseDataType.Decimal64.getMaxScale()));
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Decimal128SerDe extends DecimalSerDe {

        private static final Map<Integer, DecimalSerDe> cache = new ConcurrentHashMap<>();

        public static final DecimalSerDe of(ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Decimal128SerDe(ClickHouseColumn column) {
            this(ClickHouseChecker.nonNull(column, ClickHouseColumn.TYPE_NAME).getScale());
        }

        public Decimal128SerDe(int scale) {
            super(ClickHouseChecker.between(scale, ClickHouseValues.PARAM_SCALE, 0, ClickHouseDataType.Decimal128.getMaxScale()));
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Decimal256SerDe extends DecimalSerDe {

        private static final Map<Integer, DecimalSerDe> cache = new ConcurrentHashMap<>();

        public static final DecimalSerDe of(ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Decimal256SerDe(ClickHouseColumn column) {
            this(ClickHouseChecker.nonNull(column, ClickHouseColumn.TYPE_NAME).getScale());
        }

        public Decimal256SerDe(int scale) {
            super(ClickHouseChecker.between(scale, ClickHouseValues.PARAM_SCALE, 0, ClickHouseDataType.Decimal256.getMaxScale()));
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class FixedBytesSerDe implements ClickHouseDeserializer, ClickHouseSerializer {

        protected final int length;

        public FixedBytesSerDe(ClickHouseColumn column) {
            this(ClickHouseChecker.nonNull(column, ClickHouseColumn.TYPE_NAME).getPrecision());
        }

        public FixedBytesSerDe(int length) {
            if (length < 1) {
                throw new IllegalArgumentException("Length should be greater than zero");
            }
            this.length = length;
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class FixedStringSerDe extends FixedBytesSerDe {

        public FixedStringSerDe(ClickHouseColumn column) {
            super(column);
        }

        public FixedStringSerDe(int length) {
            super(length);
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static ClickHouseValue readByteArray(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readShortArray(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readIntegerArray(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readLongArray(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readFloatArray(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readDoubleArray(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readBool(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeBool(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readEnum8(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeEnum8(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readEnum16(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeEnum16(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readByte(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeByte(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readUInt8AsShort(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readShort(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeShort(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readUInt16AsInt(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readInteger(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeInteger(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readUInt32AsLong(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readLong(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeLong(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readFloat(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeFloat(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readDouble(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeDouble(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readInt128(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeInt128(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readUInt128(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeUInt128(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readInt256(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeInt256(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readUInt256(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeUInt256(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readIpv4(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeIpv4(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readIpv6(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeIpv6(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readBinaryString(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeBinaryString(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readTextString(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeTextString(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readUuid(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeUuid(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readGeoPoint(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeGeoPoint(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readGeoRing(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeGeoRing(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readGeoPolygon(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeGeoPolygon(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClickHouseValue readGeoMultiPolygon(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeGeoMultiPolygon(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
