package com.clickhouse.logging;

import java.util.ResourceBundle;
import java.util.function.Supplier;
import java.util.logging.Level;

/**
 * Adaptor for JDK logger.
 */
@Deprecated
public class JdkLogger implements Logger {

    private final java.util.logging.Logger logger;

    protected void log(Level level, LogMessage msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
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

    /**
     * Default constructor.
     *
     * @param logger non-null JDK logger
     */
    public JdkLogger(java.util.logging.Logger logger) {
        if (logger == null) {
            throw new IllegalArgumentException(ERROR_NULL_LOGGER);
        }
        this.logger = logger;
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
