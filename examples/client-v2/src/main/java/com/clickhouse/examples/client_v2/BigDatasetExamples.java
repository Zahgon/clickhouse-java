package com.clickhouse.examples.client_v2;

import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.data_formats.ClickHouseBinaryFormatReader;
import com.clickhouse.client.api.metrics.ClientMetrics;
import com.clickhouse.client.api.query.QueryResponse;
import lombok.extern.slf4j.Slf4j;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Slf4j
public class BigDatasetExamples {

    private final String endpoint;

    private final String user;

    private final String password;

    private final String database;

    public BigDatasetExamples(String endpoint, String user, String password, String database) {
        this.endpoint = endpoint;
        this.user = user;
        this.password = password;
        this.database = database;
    }

    void readBigSetOfNumbers(int limit, int iterations, int concurrency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Does actual request and returns time stats in format:
     *  [number of records, read time in ms, request initiation time in ms, server time in ms]
     * @param client
     * @param limit
     * @return
     */
    private long[] doReadNumbersSet(Client client, int limit) {
        final String query = DATASET_QUERY + " LIMIT " + limit;
        try (QueryResponse response = client.query(query).get(3000, TimeUnit.MILLISECONDS)) {
            ArrayList<com.clickhouse.demo_service.data.NumbersRecord> result = new ArrayList<>();
            // iterable approach is more efficient for large datasets because it doesn't load all records into memory
            ClickHouseBinaryFormatReader reader = client.newBinaryFormatReader(response);
            long start = System.nanoTime();
            while (reader.next() != null) {
                result.add(new com.clickhouse.demo_service.data.NumbersRecord(reader.getUUID("id"), reader.getLong("p1"), reader.getBigInteger("number"), reader.getFloat("p2"), reader.getDouble("p3")));
            }
            long duration = System.nanoTime() - start;
            return new long[] { result.size(), TimeUnit.NANOSECONDS.toMillis(duration), response.getMetrics().getMetric(ClientMetrics.OP_DURATION).getLong(), TimeUnit.NANOSECONDS.toMillis(response.getServerTime()) };
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch dataset", e);
        }
    }

    private static final String DATASET_QUERY = "SELECT generateUUIDv4() as id, " + "toUInt32(number) as p1, " + "number,  " + "toFloat32(number/100000) as p2, " + "toFloat64(number/100000) as p3" + " FROM system.numbers";

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void profilerDelay() {
        // Delay for a profiler
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
