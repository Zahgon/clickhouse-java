package com.clickhouse.jdbc.internal;

import java.util.List;

/**
 * Model of parsed statement when no parameters are used.
 */
public final class ParsedStatement {

    private String useDatabase;

    private boolean hasResultSet;

    private boolean insert;

    private List<String> roles;

    private boolean hasErrors;

    public void setUseDatabase(String useDatabase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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

    public String getUseDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRoles(List<String> roles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getRoles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHasErrors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHasErrors(boolean hasErrors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
