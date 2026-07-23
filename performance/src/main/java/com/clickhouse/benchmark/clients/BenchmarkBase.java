package com.clickhouse.benchmark.clients;

import com.clickhouse.benchmark.data.DataSet;
import com.clickhouse.benchmark.data.FileDataSet;
import com.clickhouse.benchmark.data.SimpleDataSet;
import com.clickhouse.benchmark.data.SyntheticDataSet;
import com.clickhouse.client.ClickHouseClient;
import com.clickhouse.client.ClickHouseCredentials;
import com.clickhouse.client.ClickHouseNode;
import com.clickhouse.client.ClickHouseNodeSelector;
import com.clickhouse.client.ClickHouseProtocol;
import com.clickhouse.client.ClickHouseResponse;
import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.ClientConfigProperties;
import com.clickhouse.client.api.enums.Protocol;
import com.clickhouse.client.api.insert.InsertResponse;
import com.clickhouse.client.api.query.GenericRecord;
import com.clickhouse.client.config.ClickHouseDefaults;
import com.clickhouse.data.ClickHouseDataProcessor;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.format.ClickHouseRowBinaryProcessor;
import com.clickhouse.jdbc.ClickHouseDriver;
import com.clickhouse.jdbc.DriverProperties;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.TearDown;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Properties;
import static com.clickhouse.benchmark.TestEnvironment.DB_NAME;
import static com.clickhouse.benchmark.TestEnvironment.cleanupEnvironment;
import static com.clickhouse.benchmark.TestEnvironment.getPassword;
import static com.clickhouse.benchmark.TestEnvironment.getServer;
import static com.clickhouse.benchmark.TestEnvironment.getUsername;
import static com.clickhouse.benchmark.TestEnvironment.isCloud;
import static com.clickhouse.benchmark.TestEnvironment.setupEnvironment;

@State(Scope.Benchmark)
public class BenchmarkBase {

    private static final Logger LOGGER = LoggerFactory.getLogger(BenchmarkBase.class);

    protected ClickHouseClient clientV1;

    protected Client clientV2;

    protected static Connection jdbcV1;

    protected static Connection jdbcV2;

    @Setup(Level.Iteration)
    public void setUpIteration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @TearDown(Level.Iteration)
    public void tearDownIteration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @State(Scope.Benchmark)
    public static class DataState {

        @Param({ "file://dataset_500k.csv" })
        String datasetSourceName;

        //        @Param({"300000", "220000", "100000", "10000"})
        @Param({ "300000" })
        int limit;

        @Param({ "data_filled" })
        String tableNameFilled;

        @Param({ "data_empty" })
        String tableNameEmpty;

        DataSet dataSet;

        ByteBuffer datasetAsRowBinaryWithNamesAndTypes;

        SyntheticDataSet syntheticDataSet;

        public void setDataSet(DataSet dataSet) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setDatasetSourceName(String datasetSourceName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setLimit(int limit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setTableNameFilled(String tableNameFilled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setTableNameEmpty(String tableNameEmpty) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DataSet getDataSet() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Setup(Level.Trial)
    public void setup(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @TearDown(Level.Trial)
    public void tearDown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void initializeTables(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void isNotNull(Object obj, boolean doWeCare) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<GenericRecord> runQuery(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<GenericRecord> runQuery(String query, boolean useDatabase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void runAndSyncQuery(String query, String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void syncQuery(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void truncateTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void dropTable(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void insertData(String tableName, InputStream dataStream, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean verifyCount(String tableName, long expectedCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static ClickHouseClient getClientV1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Client getClientV2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Client getClientV2(boolean includeDb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String jdbcURLV1(boolean isCloud) {
        ClickHouseNode node = getServer();
        if (isCloud) {
            return String.format("jdbc:clickhouse://%s:%s?clickhouse.jdbc.v1=true&ssl=true", node.getHost(), node.getPort());
        } else
            return String.format("jdbc:clickhouse://%s:%s?clickhouse.jdbc.v1=true", node.getHost(), node.getPort());
    }

    private static String jdbcURLV2(boolean isCloud) {
        ClickHouseNode node = getServer();
        if (isCloud) {
            return String.format("jdbc:clickhouse:https://%s:%s?ssl=true", node.getHost(), node.getPort());
        } else
            return String.format("jdbc:clickhouse://%s:%s", node.getHost(), node.getPort());
    }

    protected static Connection getJdbcV1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Connection getJdbcV2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void loadClickHouseRecords(DataState dataState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getSelectQuery(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getSelectQueryWithLimit(String tableName, int limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getSelectCountQuery(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getInsertQuery(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getSyncQuery(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
