package com.clickhouse.logging;

import java.util.Locale;

/**
 * Log message with arguments and/or error.
 */
@Deprecated
public final class LogMessage {

    public static LogMessage of(Object format, Object... arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final String message;

    private final Throwable throwable;

    /**
     * Default constructor.
     *
     * @param message non-null message
     * @param t       throwable
     */
    private LogMessage(String message, Throwable t) {
        this.message = message;
        this.throwable = t;
    }

    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Throwable getThrowable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasThrowable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
