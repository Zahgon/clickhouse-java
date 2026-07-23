package com.clickhouse.examples.client_v2;

import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.query.QueryResponse;
import com.clickhouse.client.api.query.QuerySettings;
import com.clickhouse.data.ClickHouseFormat;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.Strictness;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.concurrent.Future;

@Slf4j
public class TextFormatsReader {

    private static final String TABLE_NAME = "hacker_news_articles";

    Client client;

    public TextFormatsReader(String endpoint, String user, String password, String database) {
        // Create a lightweight object to interact with ClickHouse server
        Client.Builder clientBuilder = new Client.Builder().addEndpoint(endpoint).setUsername(user).setPassword(password).compressServerResponse(true).setDefaultDatabase(database);
        this.client = clientBuilder.build();
    }

    public void readAsJsonEachRow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readAsJsonEachRowButGSon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readJSONEachRowIntoArrayOfObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readJSONEachRowIntoArrayOfObjectGson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readAsCSV() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readAsTSV() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Story {

        public String title;

        public String by;

        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Record {

        public String type;

        public String title;

        public String by;
    }
}
