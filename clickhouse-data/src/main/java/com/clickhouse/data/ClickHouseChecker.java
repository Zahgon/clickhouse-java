package com.clickhouse.data;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Locale;

/**
 * Utility class for validation.
 */
@Deprecated
public final class ClickHouseChecker {

    private static final String DEFAULT_NAME = "value";

    private static final String ERR_SHOULD_BETWEEN = "%s(%s) should be between %s and %s inclusive of both values";

    private static final String ERR_SHOULD_BETWEEN_EXCLUSIVE = "%s(%s) should be between %s and %s exclusive of both values";

    private static final String ERR_SHOULD_GE = "%s(%s) should NOT be less than %s";

    static final IllegalArgumentException newException(String format, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int between(int value, int minValue, int maxValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long between(long value, long minValue, long maxValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int between(byte value, String name, byte minValue, byte maxValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int between(int value, String name, int minValue, int maxValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long between(long value, String name, long minValue, long maxValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger between(BigInteger value, BigInteger minValue, BigInteger maxValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger between(BigInteger value, String name, BigInteger minValue, BigInteger maxValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal between(BigDecimal value, BigDecimal minValue, BigDecimal maxValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal between(BigDecimal value, String name, BigDecimal minValue, BigDecimal maxValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNullOrEmpty(CharSequence value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNullOrBlank(CharSequence value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String nonBlank(String value, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String nonEmpty(String value, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final <T> T nonNull(T value, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int notLessThan(int value, String name, int minValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long notLessThan(long value, String name, long minValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger notLessThan(BigInteger value, String name, BigInteger minValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] notLongerThan(byte[] value, String name, int maxLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ClickHouseChecker() {
    }
}
