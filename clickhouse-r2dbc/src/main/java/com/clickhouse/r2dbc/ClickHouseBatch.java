package com.clickhouse.r2dbc;

import com.clickhouse.client.ClickHouseRequest;
import com.clickhouse.data.ClickHouseFormat;
import io.r2dbc.spi.Batch;
import io.r2dbc.spi.Result;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.ArrayList;
import java.util.List;

public class ClickHouseBatch implements Batch {

    private static final ClickHouseFormat PREFERRED_FORMAT = ClickHouseFormat.TabSeparatedWithNamesAndTypes;

    private ClickHouseRequest<?> request;

    final List<String> sqlList;

    public ClickHouseBatch(ClickHouseRequest<?> request) {
        this.request = request;
        this.sqlList = new ArrayList<>();
    }

    @Override
    public Batch add(String sql) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Publisher<? extends Result> execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
