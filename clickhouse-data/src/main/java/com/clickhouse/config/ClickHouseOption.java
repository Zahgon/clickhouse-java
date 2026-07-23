package com.clickhouse.config;

import java.io.Serializable;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.TimeZone;

/**
 * This defines a configuration option. To put it in a nutshell, an option is
 * composed of key, default value(which implies type of the value) and
 * description.
 */
@Deprecated
public interface ClickHouseOption extends Serializable {

    static Map<String, String> toKeyValuePairs(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T extends Serializable> T fromString(String value, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T extends Serializable> T fromString(String value, T defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets default value of the option.
     *
     * @return default value of the option
     */
    Serializable getDefaultValue();

    default Optional<String> getDefaultValueFromEnvVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<String> getDefaultValueFromSysProp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets description of the option.
     *
     * @return description of the option
     */
    String getDescription();

    default Serializable getEffectiveDefaultValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <T> T getEffectiveValue(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets key of the option.
     *
     * @return key of the option
     */
    String getKey();

    default String getPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getEnvironmentVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getSystemProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets value type of the option.
     *
     * @return value type of the option, defaults to String
     */
    Class<? extends Serializable> getValueType();

    /**
     * Checks whether the option is sensitive or not. A sensitive option should be
     * used carefully and be masked in logging for security reason.
     *
     * @return true if the option is sensitive; false otherwise
     */
    boolean isSensitive();

    /**
     * Gets name of the option.
     *
     * @return name of the option
     */
    String name();
}
