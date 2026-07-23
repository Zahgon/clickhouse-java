package com.clickhouse.r2dbc.connection;

import com.clickhouse.client.ClickHouseClient;
import com.clickhouse.client.ClickHouseConfig;
import com.clickhouse.client.ClickHouseNode;
import com.clickhouse.client.ClickHouseNodeSelector;
import com.clickhouse.client.ClickHouseProtocol;
import com.clickhouse.client.ClickHouseRequest;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;
import com.clickhouse.r2dbc.ClickHouseBatch;
import com.clickhouse.r2dbc.ClickHouseStatement;
import io.r2dbc.spi.Batch;
import io.r2dbc.spi.Connection;
import io.r2dbc.spi.ConnectionMetadata;
import io.r2dbc.spi.IsolationLevel;
import io.r2dbc.spi.Statement;
import io.r2dbc.spi.TransactionDefinition;
import io.r2dbc.spi.ValidationDepth;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Mono;
import java.time.Duration;
import java.util.function.Function;
import static reactor.core.publisher.Mono.just;

public class ClickHouseConnection implements Connection {

    private static final Logger log = LoggerFactory.getLogger(ClickHouseConnection.class);

    private static final String PRODUCT_NAME = "ClickHouse-R2dbcDriver";

    public static final int DEFAULT_TIMEOUT_FOR_CONNECTION_HEALTH_CHECK = (Integer) ClickHouseClientOption.CONNECTION_TIMEOUT.getDefaultValue();

    final ClickHouseClient client;

    final ClickHouseNode node;

    private boolean closed = false;

    ClickHouseConnection(Function<ClickHouseNodeSelector, ClickHouseNode> nodes) {
        this.node = nodes.apply(ClickHouseNodeSelector.EMPTY);
        ClickHouseConfig config = this.node.getConfig();
        this.client = ClickHouseClient.builder().option(ClickHouseClientOption.FORMAT, ClickHouseFormat.RowBinaryWithNamesAndTypes).config(config).nodeSelector(ClickHouseNodeSelector.of(this.node.getProtocol())).build();
    }

    @Override
    public Mono<Void> beginTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> beginTransaction(TransactionDefinition transactionDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Publisher<Void> close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Publisher<Void> commitTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Batch createBatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Publisher<Void> createSavepoint(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Statement createStatement(String sql) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isHttp() {
        return node.getProtocol() == ClickHouseProtocol.HTTP;
    }

    @Override
    public boolean isAutoCommit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConnectionMetadata getMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IsolationLevel getTransactionIsolationLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Publisher<Void> releaseSavepoint(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Publisher<Void> rollbackTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Publisher<Void> rollbackTransactionToSavepoint(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Publisher<Void> setAutoCommit(boolean b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Publisher<Void> setLockWaitTimeout(Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Publisher<Void> setStatementTimeout(Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> setTransactionIsolationLevel(IsolationLevel isolationLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Publisher<Boolean> validate(ValidationDepth validationDepth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
