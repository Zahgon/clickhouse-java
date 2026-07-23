package com.clickhouse.r2dbc;

import com.clickhouse.client.ClickHouseResponse;
import com.clickhouse.client.ClickHouseResponseSummary;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;
import io.r2dbc.spi.Result;
import io.r2dbc.spi.Row;
import io.r2dbc.spi.RowMetadata;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.StreamSupport;

public class ClickHouseResult implements Result {

    private static final Logger log = LoggerFactory.getLogger(ClickHouseResult.class);

    private final Flux<? extends Result.Segment> segments;

    ClickHouseResult(ClickHouseResponse response) {
        Flux<? extends RowSegment> rowSegments = Mono.just(response).flatMapMany(resp -> Flux.fromStream(StreamSupport.stream(resp.records().spliterator(), false).map(rec -> ClickHousePair.of(resp.getColumns(), rec)))).map(pair -> new ClickHouseRow(pair.getRight(), pair.getLeft())).map(RowSegment::new);
        Mono<? extends UpdateCount> updatedCount = Mono.just(response).map(ClickHouseResponse::getSummary).map(ClickHouseResponseSummary::getProgress).map(ClickHouseResponseSummary.Progress::getWrittenRows).map(UpdateCount::new);
        this.segments = Flux.concat(updatedCount, rowSegments).doOnComplete(response::close);
    }

    ClickHouseResult(Flux<? extends Result.Segment> rowSegments) {
        this.segments = rowSegments;
    }

    @Override
    public Mono<Long> getRowsUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Publisher<T> map(BiFunction<Row, RowMetadata, ? extends T> biFunction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result filter(Predicate<Segment> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Publisher<T> flatMap(Function<Segment, ? extends Publisher<? extends T>> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class RowSegment implements Result.RowSegment {

        final ClickHouseRow row;

        RowSegment(ClickHouseRow row) {
            this.row = row;
        }

        @Override
        public Row row() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    class UpdateCount implements Result.UpdateCount {

        final long updateCount;

        UpdateCount(long updateCount) {
            this.updateCount = updateCount;
        }

        @Override
        public long value() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
