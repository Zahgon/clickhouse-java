package com.clickhouse.logging;

import java.util.function.Supplier;

/**
 * Adaptor for slf4j logger.
 */
@Deprecated
public class Slf4jLogger implements Logger {

    private final org.slf4j.Logger logger;

    /**
     * Default constructor.
     *
     * @param logger non-null SLF4J logger
     */
    public Slf4jLogger(org.slf4j.Logger logger) {
        if (logger == null) {
            throw new IllegalArgumentException(ERROR_NULL_LOGGER);
        }
        this.logger = logger;
    }

    @Override
    public boolean isDebugEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isErrorEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInfoEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isWarnEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTraceEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(Supplier<?> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(Object format, Object... arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(Object message, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(Supplier<?> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(Object format, Object... arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(Object message, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(Supplier<?> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(Object format, Object... arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(Object message, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(Supplier<?> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(Object format, Object... arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(Object message, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(Supplier<?> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(Object format, Object... arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(Object message, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object unwrap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
