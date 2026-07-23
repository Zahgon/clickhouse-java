package com.clickhouse.client;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This defines protocols can be used to connect to ClickHouse.
 */
public enum ClickHouseProtocol {

    /**
     * Protocol detection is needed when establishing connection.
     */
    ANY(0, "anys"),
    /**
     * Local/File interface.
     */
    LOCAL(0, "local", "file"),
    /**
     * HTTP/HTTPS interface.
     */
    HTTP(8123, 8443, "http", "https"),
    /**
     * Native interface.
     */
    TCP(9000, 9440, "native", "tcp", "tcps"),
    /**
     * MySQL interface.
     */
    // ClickHouse does not support secured MySQL interface
    MYSQL(9004, "mysql"),
    /**
     * PostgreSQL interface.
     */
    POSTGRESQL(9005, "postgres", "postgresql", "pgsql"),
    /**
     * Inter-server.
     */
    // INTERSERVER(9009),
    /**
     * GRPC interface.
     */
    GRPC(9100, "grpc", "grpcs");

    public static ClickHouseProtocol fromUriScheme(String scheme) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final int defaultPort;

    private final int defaultSecurePort;

    private final List<String> schemes;

    ClickHouseProtocol(int defaultPort, String... schemes) {
        this(defaultPort, defaultPort, schemes);
    }

    ClickHouseProtocol(int defaultPort, int defaultSecurePort, String... schemes) {
        this.defaultPort = defaultPort;
        this.defaultSecurePort = defaultSecurePort;
        int len = schemes != null ? schemes.length : 0;
        if (len > 0) {
            List<String> list = new ArrayList<>(len);
            for (String scheme : schemes) {
                if (scheme != null) {
                    list.add(scheme);
                }
            }
            this.schemes = Collections.unmodifiableList(list);
        } else {
            this.schemes = Collections.emptyList();
        }
    }

    public int getDefaultPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDefaultSecurePort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getUriSchemes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
