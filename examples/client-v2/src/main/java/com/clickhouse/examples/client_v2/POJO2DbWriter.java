package com.clickhouse.examples.client_v2;

import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.insert.InsertSettings;
import com.clickhouse.client.api.query.QueryResponse;
import com.clickhouse.examples.client_v2.data.ArticleViewEvent;
import lombok.extern.slf4j.Slf4j;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

@Slf4j
public class POJO2DbWriter {

    private static final String TABLE_NAME = "article_view_events";

    private static final int EVENTS_BATCH_SIZE = 10;

    Client client;

    String database;

    ArrayList<ArticleViewEvent> events;

    private AtomicBoolean classRegistered = new AtomicBoolean(false);

    public POJO2DbWriter(String endpoint, String user, String password, String database) {
        // Create a lightweight object to interact with ClickHouse server
        Client.Builder clientBuilder = new Client.Builder().addEndpoint(endpoint).setUsername(user).setPassword(password).compressServerResponse(true).setDefaultDatabase(database);
        this.client = clientBuilder.build();
        this.database = database;
        this.events = new ArrayList<>();
    }

    public boolean isServerAlive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void printLastEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void submit(ArticleViewEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void flush() {
        client.insert(TABLE_NAME, events, new InsertSettings());
    }
}
