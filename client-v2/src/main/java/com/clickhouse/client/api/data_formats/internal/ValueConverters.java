package com.clickhouse.client.api.data_formats.internal;

import com.google.common.collect.ImmutableMap;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Collections;
import java.util.Map;
import java.util.function.Function;

public final class ValueConverters {

    // <source type, <target type, converter>>
    private final Map<Class<?>, Map<Class<?>, Function<Object, Object>>> classConverters;

    // <target type, converter>
    private final ImmutableMap<Class<?>, Function<Object, Object>> numberConverters;

    public ValueConverters() {
        ImmutableMap.Builder<Class<?>, Function<Object, Object>> numberConvertersBuilder = ImmutableMap.builder();
        numberConvertersBuilder.put(String.class, this::convertNumberToString);
        numberConvertersBuilder.put(Boolean.class, this::convertNumberToBoolean);
        numberConvertersBuilder.put(byte.class, this::convertNumberToByte);
        numberConvertersBuilder.put(short.class, this::convertNumberToShort);
        numberConvertersBuilder.put(int.class, this::convertNumberToInt);
        numberConvertersBuilder.put(long.class, this::convertNumberToLong);
        numberConvertersBuilder.put(float.class, this::convertNumberToFloat);
        numberConvertersBuilder.put(double.class, this::convertNumberToDouble);
        numberConvertersBuilder.put(Byte.class, this::convertNumberToByte);
        numberConvertersBuilder.put(Short.class, this::convertNumberToShort);
        numberConvertersBuilder.put(Integer.class, this::convertNumberToInt);
        numberConvertersBuilder.put(Long.class, this::convertNumberToLong);
        numberConvertersBuilder.put(Float.class, this::convertNumberToFloat);
        numberConvertersBuilder.put(Double.class, this::convertNumberToDouble);
        numberConvertersBuilder.put(BigInteger.class, this::convertNumberToBigInteger);
        numberConvertersBuilder.put(BigDecimal.class, this::convertNumberToBigDecimal);
        numberConverters = numberConvertersBuilder.build();
        ImmutableMap.Builder<Class<?>, Map<Class<?>, Function<Object, Object>>> mapBuilder = ImmutableMap.builder();
        mapBuilder.put(byte.class, numberConverters);
        mapBuilder.put(short.class, numberConverters);
        mapBuilder.put(int.class, numberConverters);
        mapBuilder.put(long.class, numberConverters);
        mapBuilder.put(float.class, numberConverters);
        mapBuilder.put(double.class, numberConverters);
        mapBuilder.put(Byte.class, numberConverters);
        mapBuilder.put(Short.class, numberConverters);
        mapBuilder.put(Integer.class, numberConverters);
        mapBuilder.put(Long.class, numberConverters);
        mapBuilder.put(Float.class, numberConverters);
        mapBuilder.put(Double.class, numberConverters);
        mapBuilder.put(BigInteger.class, numberConverters);
        mapBuilder.put(BigDecimal.class, numberConverters);
        ImmutableMap.Builder<Class<?>, Function<Object, Object>> booleanMapBuilder = ImmutableMap.builder();
        booleanMapBuilder.put(byte.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(short.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(int.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(long.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(float.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(double.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(Byte.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(Short.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(Integer.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(Long.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(Float.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(Double.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(BigInteger.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(BigDecimal.class, this::convertBooleanToNumber);
        booleanMapBuilder.put(String.class, this::convertBooleanToString);
        booleanMapBuilder.put(Boolean.class, this::convertBooleanToBoolean);
        booleanMapBuilder.put(boolean.class, this::convertBooleanToBoolean);
        mapBuilder.put(Boolean.class, booleanMapBuilder.build());
        mapBuilder.put(boolean.class, booleanMapBuilder.build());
        ImmutableMap.Builder<Class<?>, Function<Object, Object>> stringMapBuilder = ImmutableMap.builder();
        stringMapBuilder.put(byte.class, this::convertStringToByte);
        stringMapBuilder.put(short.class, this::convertStringToShort);
        stringMapBuilder.put(int.class, this::convertStringToInt);
        stringMapBuilder.put(long.class, this::convertStringToLong);
        stringMapBuilder.put(float.class, this::convertStringToFloat);
        stringMapBuilder.put(double.class, this::convertStringToDouble);
        stringMapBuilder.put(Byte.class, this::convertStringToByte);
        stringMapBuilder.put(Short.class, this::convertStringToShort);
        stringMapBuilder.put(Integer.class, this::convertStringToInt);
        stringMapBuilder.put(Long.class, this::convertStringToLong);
        stringMapBuilder.put(Float.class, this::convertStringToFloat);
        stringMapBuilder.put(Double.class, this::convertStringToDouble);
        stringMapBuilder.put(Boolean.class, this::convertStringToBoolean);
        stringMapBuilder.put(String.class, this::convertStringToString);
        stringMapBuilder.put(byte[].class, this::convertStringToBytes);
        stringMapBuilder.put(URL.class, this::convertStringToURL);
        mapBuilder.put(String.class, stringMapBuilder.build());
        mapBuilder.put(java.sql.Date.class, ImmutableMap.of(java.sql.Date.class, this::convertSqlDateToSqlDate, String.class, this::convertDateToString));
        mapBuilder.put(Time.class, ImmutableMap.of(Time.class, this::convertSqlTimeToSqlTime, String.class, this::convertTimeToString));
        mapBuilder.put(Timestamp.class, ImmutableMap.of(Timestamp.class, this::convertSqlTimestampToSqlTimestamp, String.class, this::convertTimestampToString));
        classConverters = mapBuilder.build();
    }

    // Boolean to any
    public Boolean convertBooleanToBoolean(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Number convertBooleanToNumber(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String convertBooleanToString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // String to any
    public String convertStringToString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] convertStringToBytes(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean convertStringToBoolean(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte convertStringToByte(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public short convertStringToShort(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int convertStringToInt(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long convertStringToLong(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float convertStringToFloat(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double convertStringToDouble(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URL convertStringToURL(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Number to any
    public String convertNumberToString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean convertNumberToBoolean(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte convertNumberToByte(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public short convertNumberToShort(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int convertNumberToInt(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long convertNumberToLong(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float convertNumberToFloat(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double convertNumberToDouble(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigInteger convertNumberToBigInteger(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigDecimal convertNumberToBigDecimal(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Date & Time converters
    public java.sql.Date convertSqlDateToSqlDate(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Time convertSqlTimeToSqlTime(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Timestamp convertSqlTimestampToSqlTimestamp(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String convertDateToString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String convertTimeToString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String convertTimestampToString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Class<?>, Function<Object, Object>> getConvertersForType(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
