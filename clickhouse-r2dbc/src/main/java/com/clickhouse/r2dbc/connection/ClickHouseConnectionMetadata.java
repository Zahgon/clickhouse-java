package com.clickhouse.r2dbc.connection;

import java.util.concurrent.atomic.AtomicReference;
import com.clickhouse.client.ClickHouseClient;
import com.clickhouse.client.ClickHouseNode;
import com.clickhouse.client.ClickHouseResponse;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;
import io.r2dbc.spi.ConnectionMetadata;

public class ClickHouseConnectionMetadata implements ConnectionMetadata {

    private static final Logger log = LoggerFactory.getLogger(ClickHouseConnectionMetadata.class);

    final ClickHouseClient client;

    final ClickHouseNode server;

    private final AtomicReference<String> serverVersion = new AtomicReference<>("");

    ClickHouseConnectionMetadata(ClickHouseClient client, ClickHouseNode server) {
        this.client = client;
        this.server = server;
    }

    @Override
    public String getDatabaseProductName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDatabaseVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
