package com.clickhouse.logging;

/**
 * Adaptor of slf4j logger factory.
 */
@Deprecated
public class Slf4jLoggerFactory extends LoggerFactory {

    @Override
    public Logger get(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Logger get(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
