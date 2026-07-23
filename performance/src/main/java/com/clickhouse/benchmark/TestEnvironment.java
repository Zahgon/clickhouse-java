package com.clickhouse.benchmark;

import com.clickhouse.client.ClickHouseCredentials;
import com.clickhouse.client.ClickHouseNode;
import com.clickhouse.client.ClickHouseProtocol;
import com.clickhouse.client.config.ClickHouseClientOption;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testcontainers.clickhouse.ClickHouseContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import java.net.InetSocketAddress;
import java.time.Duration;
import java.util.Collections;
import static com.clickhouse.benchmark.clients.BenchmarkBase.runQuery;
import static java.time.temporal.ChronoUnit.SECONDS;

public class TestEnvironment {

    private static final Logger LOGGER = LoggerFactory.getLogger(TestEnvironment.class);

    public static final String DB_NAME = "jmh_benchmarks_" + System.currentTimeMillis();

    private static final String CLICKHOUSE_DOCKER_IMAGE = "clickhouse/clickhouse-server:latest";

    private static ClickHouseNode serverNode;

    private static ClickHouseContainer container;

    //Environment Variables
    public static boolean isCloud() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getUsername() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseNode getServer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //Initialization and Teardown methods
    public static void setupEnvironment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void cleanupEnvironment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void createDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void dropDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
