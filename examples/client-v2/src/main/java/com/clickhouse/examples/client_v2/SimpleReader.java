package com.clickhouse.examples.client_v2;

import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.data_formats.ClickHouseBinaryFormatReader;
import com.clickhouse.client.api.data_formats.RowBinaryWithNamesAndTypesFormatReader;
import com.clickhouse.client.api.metrics.ClientMetrics;
import com.clickhouse.client.api.query.GenericRecord;
import com.clickhouse.client.api.query.QueryResponse;
import com.clickhouse.client.api.query.QuerySettings;
import com.clickhouse.client.api.query.Records;
import lombok.extern.slf4j.Slf4j;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/**
 * <p>Example class showing how to read data from ClickHouse server using the new ClickHouse client.</p>
 * <p>Method {@link Client#query(String, QuerySettings)} returns a {@link Future} for {@link QueryResponse}. The last
 * one is an object providing access to query results and actual data returned by server. The data is accessible thru
 * an InputStream what makes it possible to be used with any data reader. Library provides most essential readers.
 * If response is in well known format like CSV than it is possible to use any 3rd-party library that can read from a stream.
 * </p>
 *
 * <p>Readers may be found in the package {@code com.clickhouse.client.api.data_formats}. Here are readers for RowBinary formats:</p>
 * <ul>
 *     <li>{@link com.clickhouse.client.api.data_formats.RowBinaryFormatReader}</li>
 *     <li>{@link com.clickhouse.client.api.data_formats.RowBinaryWithNamesFormatReader}</li>
 *     <li>{@link com.clickhouse.client.api.data_formats.RowBinaryWithNamesAndTypesFormatReader}</li>
 * </ul>
 */
@Slf4j
public class SimpleReader {

    private static final String TABLE_NAME = "hacker_news_articles";

    Client client;

    public SimpleReader(String endpoint, String user, String password, String database) {
        // Create a lightweight object to interact with ClickHouse server
        Client.Builder clientBuilder = new Client.Builder().addEndpoint(endpoint).setUsername(user).setPassword(password).compressServerResponse(true).setDefaultDatabase(database);
        this.client = clientBuilder.build();
    }

    public boolean isServerAlive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readDataUsingBinaryFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readDataAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
