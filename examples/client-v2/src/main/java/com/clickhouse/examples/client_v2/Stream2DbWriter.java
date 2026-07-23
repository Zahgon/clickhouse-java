package com.clickhouse.examples.client_v2;

import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.insert.InsertResponse;
import com.clickhouse.client.api.insert.InsertSettings;
import com.clickhouse.client.api.metrics.ServerMetrics;
import com.clickhouse.data.ClickHouseFormat;
import lombok.extern.slf4j.Slf4j;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * <p>Example class showing how to pass raw data stream to the new ClickHouse client.</p>
 * <p>Input data is passed as a InputStream to the {@link com.clickhouse.client.api.Client#insert(String, InputStream, ClickHouseFormat, InsertSettings)}
 * and the format is specified there too.</p>
 */
@Slf4j
public class Stream2DbWriter {

    private static final String TABLE_NAME = "hacker_news_articles";

    Client client;

    String database;

    public Stream2DbWriter(String endpoint, String user, String password, String database) {
        // Create a lightweight object to interact with ClickHouse server
        Client.Builder clientBuilder = new Client.Builder().addEndpoint(endpoint).setUsername(user).setPassword(password).compressServerResponse(true).setDefaultDatabase(database);
        this.client = clientBuilder.build();
        this.database = database;
    }

    public boolean isServerAlive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Initializes a table for the specific dataset
    public void resetTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insertData_JSONEachRowFormat(InputStream inputStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
