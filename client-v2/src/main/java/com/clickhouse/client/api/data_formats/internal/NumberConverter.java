package com.clickhouse.client.api.data_formats.internal;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class NumberConverter {

    public static final Map<NumberType, Function<Object, ?>> NUMBER_CONVERTERS = getNumberConverters();

    public enum NumberType {

        Byte("byte"),
        Short("short"),
        Int("int"),
        Long("long"),
        BigInteger("BigInteger"),
        Float("float"),
        Double("double"),
        BigDecimal("BigDecimal"),
        Boolean("boolean");

        private final String typeName;

        NumberType(String typeName) {
            this.typeName = typeName;
        }

        public String getTypeName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static byte toByte(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static short toShort(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int toInt(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long toLong(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger toBigInteger(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float toFloat(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double toDouble(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal toBigDecimal(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Map<NumberType, Function<Object, ?>> getNumberConverters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
