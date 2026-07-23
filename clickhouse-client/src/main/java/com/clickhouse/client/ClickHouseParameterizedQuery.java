package com.clickhouse.client;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.ClickHouseValues;

/**
 * A parameterized query is a parsed query with parameters being extracted for
 * substitution.
 * <p>
 * Here parameter is define in the format of {@code :<name>[(<type>)]}. It
 * starts with colon, immediately followed by name, and then optionally type
 * within brackets. For example: in query "select :no as no, :name(String) as
 * name", we have two parameters: {@code no} and {@code name}. Moreover, type of
 * the last parameter is {@code String}.
 */
@Deprecated
public class ClickHouseParameterizedQuery implements Serializable {

    private static final long serialVersionUID = 8108887349618342152L;

    /**
     * A part of query.
     */
    protected static class QueryPart implements Serializable {

        public final String part;

        public final int paramIndex;

        public final String paramName;

        public final ClickHouseColumn paramType;

        protected QueryPart(ClickHouseConfig config, String part, int paramIndex, String paramName, String paramType, Map<String, ClickHouseValue> map) {
            this.part = part;
            this.paramIndex = paramIndex;
            this.paramName = paramName != null ? paramName : String.valueOf(paramIndex);
            if (paramType != null) {
                this.paramType = ClickHouseColumn.of("", paramType);
                map.put(paramName, this.paramType.newValue(config));
            } else {
                this.paramType = null;
                map.putIfAbsent(paramName, null);
            }
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static String apply(String sql, Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void apply(StringBuilder builder, String sql, Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseParameterizedQuery of(ClickHouseConfig config, String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final ClickHouseConfig config;

    protected final String originalQuery;

    private final List<QueryPart> parts;

    private final Map<String, ClickHouseValue> names;

    private final String lastPart;

    /**
     * Default constructor.
     *
     * @param config non-null config
     * @param query  non-blank query
     */
    protected ClickHouseParameterizedQuery(ClickHouseConfig config, String query) {
        this.config = ClickHouseChecker.nonNull(config, ClickHouseConfig.TYPE_NAME);
        originalQuery = ClickHouseChecker.nonBlank(query, "query");
        parts = new LinkedList<>();
        names = new LinkedHashMap<>();
        lastPart = parse();
    }

    protected void addPart(String part, int paramIndex, String paramType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds part of query and the following parameter.
     *
     * @param part       part of the query, between previous and current parameter
     * @param paramIndex zero-based index of the parameter
     * @param paramName  name of the parameter, null means
     *                   {@code String.valueOf(paramIndex)}
     * @param paramType  type of the parameter, could be null
     */
    protected void addPart(String part, int paramIndex, String paramName, String paramType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<QueryPart> getParts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String parse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected StringBuilder appendLastPartIfExists(StringBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String toSqlExpression(String paramName, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(StringBuilder builder, Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(StringBuilder builder, Collection<String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(StringBuilder builder, Object param, Object... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(StringBuilder builder, Object[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(StringBuilder builder, String param, String... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(StringBuilder builder, String[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOriginalQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String[]> getQueryParts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseValue[] getParameterTemplates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
