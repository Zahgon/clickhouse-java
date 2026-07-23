package com.clickhouse.jdbc.internal;

import java.util.Arrays;
import java.util.List;

/**
 * Model of parsed statement with parameters
 */
public final class ParsedPreparedStatement {

    private String table;

    private String database;

    private String useDatabase;

    private String[] insertColumns;

    private boolean useFunction;

    private boolean hasErrors;

    private boolean hasResultSet;

    private boolean insert;

    private boolean insertWithSelect;

    private List<String> roles;

    private int argCount;

    private int[] paramPositions = new int[16];

    private int assignValuesListStartPosition = -1;

    private int assignValuesListStopPosition = -1;

    private int assignValuesGroups = 0;

    public void setHasResultSet(boolean hasResultSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHasResultSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInsert(boolean insert) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInsert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInsertWithSelect(boolean insertWithSelect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInsertWithSelect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getArgCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getInsertColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInsertColumns(String[] insertColumns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTable(String table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDatabase(String database) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getParamPositions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRoles(List<String> roles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getRoles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAssignValuesListStartPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignValuesListStartPosition(int assignValuesListStartPosition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAssignValuesListStopPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignValuesListStopPosition(int assignValuesListStopPosition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUseDatabase(String useDatabase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUseDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignValuesGroups(int assignValuesGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAssignValuesGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUseFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUseFunction(boolean useFunction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHasErrors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHasErrors(boolean hasErrors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void appendParameter(int startIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
