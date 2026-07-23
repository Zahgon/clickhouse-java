package com.clickhouse.client.api.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class ValidationUtils {

    public static final int TCP_PORT_NUMBER_MAX = (1 << 16) - 1;

    public static void checkRange(int value, int min, int max, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkRange(long value, long min, long max, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkPositive(int value, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkNonBlank(String value, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkNotNull(Object value, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkValueFromSet(Object value, String name, Set<?> validValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Set<T> whiteList(T... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class SettingsValidationException extends IllegalArgumentException {

        private static final long serialVersionUID = 1L;

        private final String key;

        public SettingsValidationException(String key, String message) {
            super(message);
            this.key = key;
        }
    }
}
