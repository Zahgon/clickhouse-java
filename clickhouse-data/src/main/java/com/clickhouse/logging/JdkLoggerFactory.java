package com.clickhouse.logging;

/**
 * Adaptor of JDK logger factory.
 */
@Deprecated
public class JdkLoggerFactory extends LoggerFactory {

    @Override
    public Logger get(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
