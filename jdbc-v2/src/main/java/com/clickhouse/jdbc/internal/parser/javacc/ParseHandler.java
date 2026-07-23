package com.clickhouse.jdbc.internal.parser.javacc;

import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class ParseHandler {

    public String handleMacro(String name, List<String> parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String handleParameter(String cluster, String database, String table, int columnIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseSqlStatement handleStatement(String sql, StatementType stmtType, String cluster, String database, String table, String input, String compressAlgorithm, String compressLevel, String format, String file, List<Integer> parameters, Map<String, Integer> positions, Map<String, String> settings, Set<String> tempTables, int valueGroup, boolean funcUsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
