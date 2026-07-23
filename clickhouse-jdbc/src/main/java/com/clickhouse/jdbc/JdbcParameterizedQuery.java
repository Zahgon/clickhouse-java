package com.clickhouse.jdbc;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import com.clickhouse.client.ClickHouseConfig;
import com.clickhouse.client.ClickHouseParameterizedQuery;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.data.ClickHouseValues;

/**
 * A parameterized query is a parsed query with parameters being extracted for
 * substitution.
 */
@Deprecated
public final class JdbcParameterizedQuery extends ClickHouseParameterizedQuery {

    public static JdbcParameterizedQuery of(ClickHouseConfig config, String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private JdbcParameterizedQuery(ClickHouseConfig config, String query) {
        super(config, query);
    }

    @Override
    protected String parse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void apply(StringBuilder builder, Collection<String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void apply(StringBuilder builder, Object param, Object... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void apply(StringBuilder builder, Object[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void apply(StringBuilder builder, String param, String... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void apply(StringBuilder builder, String[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
