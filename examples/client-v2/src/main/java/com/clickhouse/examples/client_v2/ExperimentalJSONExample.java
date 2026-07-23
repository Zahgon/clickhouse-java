package com.clickhouse.examples.client_v2;

import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.command.CommandSettings;
import com.clickhouse.client.api.data_formats.ClickHouseBinaryFormatReader;
import com.clickhouse.client.api.insert.InsertResponse;
import com.clickhouse.client.api.insert.InsertSettings;
import com.clickhouse.client.api.internal.ServerSettings;
import com.clickhouse.client.api.query.QueryResponse;
import com.clickhouse.examples.client_v2.data.PojoWithJSON;
import lombok.extern.slf4j.Slf4j;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
public class ExperimentalJSONExample {

    Client client;

    public ExperimentalJSONExample(String endpoint, String user, String password, String database) {
        // Create a lightweight object to interact with ClickHouse server
        Client.Builder clientBuilder = new Client.Builder().addEndpoint(endpoint).setUsername(user).setPassword(password).compressServerResponse(true).// allow experimental JSON type
        serverSetting("allow_experimental_json_type", "1").// allow JSON transcoding as a string
        serverSetting(ServerSettings.INPUT_FORMAT_BINARY_READ_JSON_AS_STRING, "1").serverSetting(ServerSettings.OUTPUT_FORMAT_BINARY_WRITE_JSON_AS_STRING, "1").setDefaultDatabase(database);
        this.client = clientBuilder.build();
    }

    final String tableName = "pojo_with_json_table";

    final String createSQL = PojoWithJSON.createTable(tableName);

    final String originalJsonStr = "{\"a\":{\"b\":\"42\"},\"c\":[\"1\",\"2\",\"3\"]}";

    public void writeData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
