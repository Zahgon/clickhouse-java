package com.clickhouse.jdbc.internal.parser.javacc;

public enum StatementType {

    // unknown statement
    UNKNOWN(LanguageType.UNKNOWN, OperationType.UNKNOWN, false),
    // alter statement
    ALTER(LanguageType.DDL, OperationType.UNKNOWN, false),
    // delete statement
    ALTER_DELETE(LanguageType.DML, OperationType.WRITE, false),
    // update statement
    ALTER_UPDATE(LanguageType.DML, OperationType.WRITE, false),
    // attach statement
    ATTACH(LanguageType.DDL, OperationType.UNKNOWN, false),
    // check statement
    CHECK(LanguageType.DDL, OperationType.UNKNOWN, true),
    // create statement
    CREATE(LanguageType.DDL, OperationType.UNKNOWN, false),
    // the upcoming light-weight delete statement
    DELETE(LanguageType.DML, OperationType.WRITE, false),
    // describe/desc statement
    DESCRIBE(LanguageType.DDL, OperationType.READ, true),
    // detach statement
    DETACH(LanguageType.DDL, OperationType.UNKNOWN, false),
    // drop statement
    DROP(LanguageType.DDL, OperationType.UNKNOWN, false),
    // exists statement
    EXISTS(LanguageType.DML, OperationType.READ, true),
    // explain statement
    EXPLAIN(LanguageType.DDL, OperationType.READ, true),
    // grant statement
    GRANT(LanguageType.DCL, OperationType.UNKNOWN, true),
    // insert statement
    INSERT(LanguageType.DML, OperationType.WRITE, false),
    // kill statement
    KILL(LanguageType.DCL, OperationType.UNKNOWN, false),
    // optimize statement
    OPTIMIZE(LanguageType.DDL, OperationType.UNKNOWN, false),
    // rename statement
    RENAME(LanguageType.DDL, OperationType.UNKNOWN, false),
    // revoke statement
    REVOKE(LanguageType.DCL, OperationType.UNKNOWN, true),
    // select statement
    SELECT(LanguageType.DML, OperationType.READ, true),
    // set statement
    SET(LanguageType.DCL, OperationType.UNKNOWN, true),
    // show statement
    SHOW(LanguageType.DDL, OperationType.READ, true),
    // system statement
    SYSTEM(LanguageType.DDL, OperationType.UNKNOWN, false),
    // truncate statement
    TRUNCATE(LanguageType.DDL, OperationType.UNKNOWN, true),
    // the upcoming light-weight update statement
    UPDATE(LanguageType.DML, OperationType.WRITE, false),
    // use statement
    USE(LanguageType.DDL, OperationType.UNKNOWN, true),
    // watch statement
    WATCH(LanguageType.DDL, OperationType.UNKNOWN, true),
    // TCL statement
    TRANSACTION(LanguageType.TCL, OperationType.WRITE, true),
    UNDROP(LanguageType.DDL, OperationType.UNKNOWN, false),
    MOVE(LanguageType.DCL, OperationType.UNKNOWN, false),
    EXCHANGE(LanguageType.DML, OperationType.UNKNOWN, false);

    private LanguageType langType;

    private OperationType opType;

    private boolean idempotent;

    StatementType(LanguageType langType, OperationType operationType, boolean idempotent) {
        this.langType = langType;
        this.opType = operationType;
        this.idempotent = idempotent;
    }

    LanguageType getLanguageType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    OperationType getOperationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isIdempotent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
