package com.clickhouse.jdbc;

import java.sql.DriverPropertyInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Map.Entry;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;

/**
 * JDBC-specific configuration.
 */
@Deprecated
public class JdbcConfig {

    private static final Logger log = LoggerFactory.getLogger(JdbcConfig.class);

    public static final String PROP_AUTO_COMMIT = "autoCommit";

    public static final String PROP_CREATE_DATABASE = "createDatabaseIfNotExist";

    public static final String PROP_CONTINUE_BATCH = "continueBatchOnError";

    public static final String PROP_DATABASE_TERM = "databaseTerm";

    public static final String PROP_DIALECT = "dialect";

    public static final String PROP_EXTERNAL_DATABASE = "externalDatabase";

    public static final String PROP_FETCH_SIZE = "fetchSize";

    public static final String PROP_LOCAL_FILE = "localFile";

    public static final String PROP_JDBC_COMPLIANT = "jdbcCompliant";

    public static final String PROP_NAMED_PARAM = "namedParameter";

    public static final String PROP_NULL_AS_DEFAULT = "nullAsDefault";

    public static final String PROP_TX_SUPPORT = "transactionSupport";

    public static final String PROP_TYPE_MAP = "typeMappings";

    public static final String PROP_WRAPPER_OBJ = "wrapperObject";

    static final String TERM_COMMENT = "comment";

    static final String TERM_DATABASE = "database";

    static final String TERM_TABLE = "table";

    static final String TERM_CATALOG = "catalog";

    static final String TERM_SCHEMA = "schema";

    private static final String BOOLEAN_FALSE = "false";

    private static final String BOOLEAN_TRUE = "true";

    private static final String DEFAULT_AUTO_COMMIT = BOOLEAN_TRUE;

    private static final String DEFAULT_CREATE_DATABASE = BOOLEAN_FALSE;

    private static final String DEFAULT_CONTINUE_BATCH = BOOLEAN_FALSE;

    private static final String DEFAULT_DATABASE_TERM = TERM_CATALOG;

    private static final String DEFAULT_DIALECT = "";

    private static final String DEFAULT_EXTERNAL_DATABASE = BOOLEAN_TRUE;

    private static final String DEFAULT_FETCH_SIZE = "0";

    private static final String DEFAULT_LOCAL_FILE = BOOLEAN_FALSE;

    private static final String DEFAULT_JDBC_COMPLIANT = BOOLEAN_TRUE;

    private static final String DEFAULT_NAMED_PARAM = BOOLEAN_FALSE;

    private static final String DEFAULT_NULL_AS_DEFAULT = "0";

    private static final String DEFAULT_TX_SUPPORT = BOOLEAN_FALSE;

    private static final String DEFAULT_TYPE_MAP = "";

    private static final String DEFAULT_WRAPPER_OBJ = BOOLEAN_FALSE;

    static DriverPropertyInfo newDriverProperty(String name, String defaultValue, String description, String... choices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<DriverPropertyInfo> getDriverProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String removeAndGetPropertyValue(Properties props, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean extractBooleanValue(Properties props, String key, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int extractIntValue(Properties props, String key, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO return JdbcDialect
    JdbcTypeMapping extractDialectValue(Properties props, String key, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String extractStringValue(Properties props, String key, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Map<String, Class<?>> extractTypeMapValue(Properties props, String key, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Properties properties;

    private final boolean autoCommit;

    private final boolean createDb;

    private final boolean continueBatch;

    private final int fetchSize;

    private final boolean localFile;

    private final boolean jdbcCompliant;

    private final String databaseTerm;

    private final JdbcTypeMapping dialect;

    private final boolean externalDatabase;

    private final boolean namedParameter;

    private final int nullAsDefault;

    private final boolean txSupport;

    private final Map<String, Class<?>> typeMap;

    private final boolean wrapperObject;

    public JdbcConfig() {
        this(null);
    }

    public JdbcConfig(Properties props) {
        this.properties = new Properties();
        this.autoCommit = extractBooleanValue(props, PROP_AUTO_COMMIT, DEFAULT_AUTO_COMMIT);
        this.createDb = extractBooleanValue(props, PROP_CREATE_DATABASE, DEFAULT_CREATE_DATABASE);
        this.continueBatch = extractBooleanValue(props, PROP_CONTINUE_BATCH, DEFAULT_CONTINUE_BATCH);
        this.databaseTerm = extractStringValue(props, PROP_DATABASE_TERM, DEFAULT_DATABASE_TERM);
        this.dialect = extractDialectValue(props, PROP_DIALECT, DEFAULT_DIALECT);
        this.externalDatabase = extractBooleanValue(props, PROP_EXTERNAL_DATABASE, DEFAULT_EXTERNAL_DATABASE);
        this.fetchSize = extractIntValue(props, PROP_FETCH_SIZE, DEFAULT_FETCH_SIZE);
        this.localFile = extractBooleanValue(props, PROP_LOCAL_FILE, DEFAULT_LOCAL_FILE);
        this.jdbcCompliant = extractBooleanValue(props, PROP_JDBC_COMPLIANT, DEFAULT_JDBC_COMPLIANT);
        this.namedParameter = extractBooleanValue(props, PROP_NAMED_PARAM, DEFAULT_NAMED_PARAM);
        this.nullAsDefault = extractIntValue(props, PROP_NULL_AS_DEFAULT, DEFAULT_NULL_AS_DEFAULT);
        this.txSupport = extractBooleanValue(props, PROP_TX_SUPPORT, DEFAULT_TX_SUPPORT);
        this.typeMap = extractTypeMapValue(props, PROP_TYPE_MAP, DEFAULT_TYPE_MAP);
        this.wrapperObject = extractBooleanValue(props, PROP_WRAPPER_OBJ, DEFAULT_WRAPPER_OBJ);
    }

    public boolean isAutoCommit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCreateDbIfNotExist() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isContinueBatchOnError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFetchSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean useLocalFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDatabaseTerm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean useCatalog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean useSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JdbcTypeMapping getDialect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isExternalDatabaseSupported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Class<?>> getTypeMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isJdbcCompliant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTransactionSupported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNullAsDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean useNamedParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean useWrapperObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Properties getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
