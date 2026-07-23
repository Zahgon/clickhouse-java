package com.clickhouse.client.api.data_formats.internal;

import com.clickhouse.client.api.ClientException;
import com.clickhouse.client.api.DataTypeUtils;
import com.clickhouse.client.api.internal.DataTypeConverter;
import com.clickhouse.client.api.metadata.NoSuchColumnException;
import com.clickhouse.client.api.metadata.TableSchema;
import com.clickhouse.client.api.query.GenericRecord;
import com.clickhouse.client.api.query.NullValueException;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.value.ClickHouseBitmap;
import com.clickhouse.data.value.ClickHouseGeoMultiPolygonValue;
import com.clickhouse.data.value.ClickHouseGeoPointValue;
import com.clickhouse.data.value.ClickHouseGeoPolygonValue;
import com.clickhouse.data.value.ClickHouseGeoRingValue;
import com.google.common.collect.ImmutableList;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.temporal.TemporalAmount;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;

public class MapBackedRecord implements GenericRecord {

    private final Map<String, Object> record;

    private final TableSchema schema;

    private Map[] columnConverters;

    private DataTypeConverter dataTypeConverter;

    public MapBackedRecord(Map<String, Object> record, Map[] columnConverters, TableSchema schema) {
        this.record = new HashMap<>(record);
        this.schema = schema;
        this.columnConverters = columnConverters;
        this.dataTypeConverter = DataTypeConverter.INSTANCE;
    }

    public <T> T readValue(int colIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T readValue(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getString(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getString(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> T readNumberValue(String colName, NumberConverter.NumberType targetType) {
        int colIndex = schema.nameToIndex(colName);
        Function<Object, Object> converter = (Function<Object, Object>) columnConverters[colIndex].get(targetType);
        if (converter != null) {
            Object value = readValue(colName);
            if (value == null) {
                if (targetType == NumberConverter.NumberType.BigInteger || targetType == NumberConverter.NumberType.BigDecimal) {
                    return null;
                }
                throw new NullValueException("Column " + colName + " has null value and it cannot be cast to " + targetType.getTypeName());
            }
            return (T) converter.apply(value);
        } else {
            String columnTypeName = schema.getColumnByName(colName).getDataType().name();
            throw new ClientException("Column '" + colName + "' of type " + columnTypeName + " cannot be converted to '" + targetType.getTypeName() + "' value");
        }
    }

    @Override
    public byte getByte(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getShort(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getInteger(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLong(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getFloat(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getDouble(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getBoolean(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger getBigInteger(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigDecimal getBigDecimal(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getInstant(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ZonedDateTime getZonedDateTime(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Duration getDuration(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TemporalAmount getTemporalAmount(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Inet4Address getInet4Address(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Inet6Address getInet6Address(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UUID getUUID(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoPointValue getGeoPoint(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoRingValue getGeoRing(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoPolygonValue getGeoPolygon(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoMultiPolygonValue getGeoMultiPolygon(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> List<T> getList(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> T getPrimitiveArray(String colName) {
        BinaryStreamReader.ArrayValue array = readValue(colName);
        if (array == null) {
            return null;
        }
        if (array.itemType.isPrimitive()) {
            return (T) array.array;
        } else {
            throw new ClientException("Array is not of primitive type");
        }
    }

    @Override
    public byte[] getByteArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int[] getIntArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long[] getLongArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float[] getFloatArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double[] getDoubleArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean[] getBooleanArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short[] getShortArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getStringArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasValue(int colIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasValue(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte getByte(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getShort(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getInteger(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLong(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getFloat(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getDouble(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getBoolean(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigInteger getBigInteger(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigDecimal getBigDecimal(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getInstant(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ZonedDateTime getZonedDateTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Duration getDuration(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TemporalAmount getTemporalAmount(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Inet4Address getInet4Address(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Inet6Address getInet6Address(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UUID getUUID(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoPointValue getGeoPoint(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoRingValue getGeoRing(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoPolygonValue getGeoPolygon(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseGeoMultiPolygonValue getGeoMultiPolygon(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> List<T> getList(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] getByteArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int[] getIntArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long[] getLongArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float[] getFloatArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double[] getDoubleArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean[] getBooleanArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short[] getShortArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getStringArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] getObjectArray(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] getObjectArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] getTuple(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] getTuple(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte getEnum8(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte getEnum8(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getEnum16(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getEnum16(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDate getLocalDate(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDate getLocalDate(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalTime getLocalTime(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalTime getLocalTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDateTime getLocalDateTime(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDateTime getLocalDateTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OffsetDateTime getOffsetDateTime(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OffsetDateTime getOffsetDateTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmap getClickHouseBitmap(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseBitmap getClickHouseBitmap(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TableSchema getSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getObject(String colName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getObject(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
