package com.clickhouse.logging;

import java.util.ServiceLoader;

/**
 * Unified factory class to get logger.
 */
@Deprecated
public abstract class LoggerFactory {

    private static final LoggerFactory instance;

    static {
        LoggerFactory factory = null;
        for (LoggerFactory f : ServiceLoader.load(LoggerFactory.class, LoggerFactory.class.getClassLoader())) {
            if (f != null) {
                factory = f;
                break;
            }
        }
        if (factory == null) {
            try {
                if (org.slf4j.LoggerFactory.getILoggerFactory() != null) {
                    // NOSONAR
                    factory = new Slf4jLoggerFactory();
                }
            } catch (Throwable ignore) {
                // NOSONAR
                // NOSONAR
                factory = new JdkLoggerFactory();
            }
        }
        if (factory == null) {
            throw new IllegalArgumentException("No LoggerFactory found");
        }
        instance = factory;
    }

    public static Logger getLogger(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Logger getLogger(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LoggerFactory getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Logger get(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets logger for the given name.
     *
     * @param name name
     * @return logger for the given name
     */
    public abstract Logger get(String name);
}
