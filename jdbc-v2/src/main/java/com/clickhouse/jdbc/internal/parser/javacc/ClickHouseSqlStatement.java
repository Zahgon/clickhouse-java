package com.clickhouse.jdbc.internal.parser.javacc;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;

public class ClickHouseSqlStatement {

    public static final String DEFAULT_DATABASE = "system";

    public static final String DEFAULT_TABLE = "unknown";

    public static final String KEYWORD_DATABASE = "DATABASE";

    public static final String KEYWORD_EXISTS = "EXISTS";

    public static final String KEYWORD_FORMAT = "FORMAT";

    public static final String KEYWORD_REPLACE = "REPLACE";

    public static final String KEYWORD_TOTALS = "TOTALS";

    public static final String KEYWORD_VALUES = "VALUES";

    public static final String KEYWORD_TABLE_COLUMNS_START = "ColumnsStart";

    public static final String KEYWORD_TABLE_COLUMNS_END = "ColumnsEnd";

    public static final String KEYWORD_VALUES_START = "ValuesStart";

    public static final String KEYWORD_VALUES_END = "ValuesEnd";

    public static final String ROLES_COUNT_SETTINGS_KEY = "_ROLES_COUNT";

    public static final String ROLES_PREFIX_SETTINGS_KEY = "_ROLE_";

    private final String sql;

    private final StatementType stmtType;

    private final String cluster;

    private final String database;

    private final String table;

    private final String input;

    private final String compressAlgorithm;

    private final String compressLevel;

    private final String format;

    private final String file;

    private final List<Integer> parameters;

    private final Map<String, Integer> positions;

    private final Map<String, String> settings;

    private final Set<String> tempTables;

    private final int valueGroups;

    private final boolean funcUsed;

    public ClickHouseSqlStatement(String sql) {
        this(sql, StatementType.UNKNOWN, null, null, null, null, null, null, null, null, null, null, null, null, 0, false);
    }

    public ClickHouseSqlStatement(String sql, StatementType stmtType) {
        this(sql, stmtType, null, null, null, null, null, null, null, null, null, null, null, null, 0, false);
    }

    public ClickHouseSqlStatement(String sql, StatementType stmtType, String cluster, String database, String table, String input, String compressAlgorithm, String compressLevel, String format, String file, List<Integer> parameters, Map<String, Integer> positions, Map<String, String> settings, Set<String> tempTables, int valueGroups, boolean funcUsed) {
        this.sql = sql;
        this.stmtType = stmtType;
        this.cluster = cluster;
        this.database = database;
        this.table = table == null || table.isEmpty() ? DEFAULT_TABLE : table;
        this.input = input;
        this.compressAlgorithm = compressAlgorithm;
        this.compressLevel = compressLevel;
        this.format = format;
        this.file = file;
        this.valueGroups = valueGroups;
        this.funcUsed = funcUsed;
        if (parameters != null && !parameters.isEmpty()) {
            this.parameters = Collections.unmodifiableList(parameters);
        } else {
            this.parameters = Collections.emptyList();
        }
        if (positions != null && !positions.isEmpty()) {
            Map<String, Integer> p = new HashMap<>();
            for (Entry<String, Integer> e : positions.entrySet()) {
                String keyword = e.getKey();
                Integer position = e.getValue();
                if (keyword != null && position != null) {
                    p.put(keyword, position);
                }
            }
            this.positions = Collections.unmodifiableMap(p);
        } else {
            this.positions = Collections.emptyMap();
        }
        if (settings != null && !settings.isEmpty()) {
            Map<String, String> s = new LinkedHashMap<>();
            for (Entry<String, String> e : settings.entrySet()) {
                String key = e.getKey();
                String value = e.getValue();
                if (key != null && value != null) {
                    s.put(key, String.valueOf(e.getValue()));
                }
            }
            this.settings = Collections.unmodifiableMap(s);
        } else {
            this.settings = Collections.emptyMap();
        }
        if (tempTables != null && !tempTables.isEmpty()) {
            Set<String> s = new LinkedHashSet<>();
            s.addAll(tempTables);
            this.tempTables = Collections.unmodifiableSet(s);
        } else {
            this.tempTables = Collections.emptySet();
        }
    }

    public String getSQL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRecognized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDDL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDML() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMutation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTCL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFuncUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIdemponent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LanguageType getLanguageType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OperationType getOperationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StatementType getStatementType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCluster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseOrDefault(String database) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCompressAlgorithm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCompressLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getContentBetweenKeywords(String startKeyword, String endKeyword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getContentBetweenKeywords(String startKeyword, String endKeyword, int startOffset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsKeyword(String keyword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasCompressAlgorithm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasCompressLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasWithTotals() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasTempTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Integer> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getStartPosition(String keyword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEndPosition(String keyword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Integer> getPositions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getValueGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getTempTables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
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
