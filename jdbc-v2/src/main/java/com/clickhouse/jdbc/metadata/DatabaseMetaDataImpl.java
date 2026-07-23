package com.clickhouse.jdbc.metadata;

import com.clickhouse.client.api.sql.SQLUtils;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.jdbc.ClientInfoProperties;
import com.clickhouse.jdbc.ConnectionImpl;
import com.clickhouse.jdbc.Driver;
import com.clickhouse.jdbc.DriverProperties;
import com.clickhouse.jdbc.JdbcV2Wrapper;
import com.clickhouse.jdbc.internal.DetachedResultSet;
import com.clickhouse.jdbc.internal.ExceptionUtils;
import com.clickhouse.jdbc.internal.JdbcUtils;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;
import java.sql.Connection;
import java.sql.JDBCType;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.RowIdLifetime;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.sql.SQLType;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class DatabaseMetaDataImpl implements java.sql.DatabaseMetaData, JdbcV2Wrapper {

    private static final Logger log = LoggerFactory.getLogger(DatabaseMetaDataImpl.class);

    private static final int JDBC_SPEC_MAJOR_VERSION = 4;

    private static final int JDBC_SPEC_MINOR_VERSION = 2;

    public enum TableType {

        DICTIONARY("DICTIONARY"),
        LOG_TABLE("LOG TABLE"),
        MATERIALIZED_VIEW("MATERIALIZED VIEW"),
        MEMORY_TABLE("MEMORY TABLE"),
        REMOTE_TABLE("REMOTE TABLE"),
        SYSTEM_TABLE("SYSTEM TABLE"),
        TABLE("TABLE"),
        TEMPORARY_TABLE("TEMPORARY TABLE"),
        VIEW("VIEW");

        private final String typeName;

        TableType(String typeName) {
            this.typeName = typeName;
        }

        public String getTypeName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final Set<String> TABLE_TYPES = Arrays.stream(TableType.values()).map(TableType::getTypeName).collect(Collectors.toSet());

    private static final String TEMPORARY_ENGINE_PREFIX = "Temporary";

    private static final String DATABASE_PRODUCT_NAME = "ClickHouse";

    private static final String DRIVER_NAME = DATABASE_PRODUCT_NAME + " JDBC Driver";

    ConnectionImpl connection;

    private boolean useCatalogs = false;

    private String catalogPlaceholder;

    private String jdbcUrl;

    /**
     * Creates an instance of DatabaseMetaData for the given connection.
     *
     * @param connection - connection for which metadata is created
     * @param useCatalogs - if true then getCatalogs() will return non-empty list (not implemented yet)
     */
    public DatabaseMetaDataImpl(ConnectionImpl connection, boolean useCatalogs, String url) throws SQLFeatureNotSupportedException {
        if (useCatalogs) {
            throw new SQLFeatureNotSupportedException("Catalogs are not supported yet", ExceptionUtils.SQL_STATE_FEATURE_NOT_SUPPORTED);
        }
        this.connection = connection;
        this.useCatalogs = useCatalogs;
        this.catalogPlaceholder = useCatalogs ? "'local' " : "''";
        this.jdbcUrl = url;
    }

    @Override
    public boolean allProceduresAreCallable() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean allTablesAreSelectable() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getURL() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getUserName() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReadOnly() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nullsAreSortedHigh() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nullsAreSortedLow() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nullsAreSortedAtStart() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nullsAreSortedAtEnd() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDatabaseProductName() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDatabaseProductVersion() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDriverName() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDriverVersion() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDriverMajorVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDriverMinorVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean usesLocalFiles() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean usesLocalFilePerTable() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsMixedCaseIdentifiers() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean storesUpperCaseIdentifiers() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean storesLowerCaseIdentifiers() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean storesMixedCaseIdentifiers() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsMixedCaseQuotedIdentifiers() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean storesUpperCaseQuotedIdentifiers() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean storesLowerCaseQuotedIdentifiers() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean storesMixedCaseQuotedIdentifiers() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getIdentifierQuoteString() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSQLKeywords() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getNumericFunctions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getStringFunctions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSystemFunctions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTimeDateFunctions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSearchStringEscape() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getExtraNameCharacters() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsAlterTableWithAddColumn() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsAlterTableWithDropColumn() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsColumnAliasing() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nullPlusNonNullIsNull() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsConvert() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsConvert(int fromType, int toType) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsTableCorrelationNames() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsDifferentTableCorrelationNames() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsExpressionsInOrderBy() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsOrderByUnrelated() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsGroupBy() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsGroupByUnrelated() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsGroupByBeyondSelect() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsLikeEscapeClause() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsMultipleResultSets() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsMultipleTransactions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsNonNullableColumns() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsMinimumSQLGrammar() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsCoreSQLGrammar() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsExtendedSQLGrammar() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsANSI92EntryLevelSQL() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsANSI92IntermediateSQL() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsANSI92FullSQL() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsIntegrityEnhancementFacility() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsOuterJoins() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsFullOuterJoins() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsLimitedOuterJoins() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSchemaTerm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProcedureTerm() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCatalogTerm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCatalogAtStart() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCatalogSeparator() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsSchemasInDataManipulation() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsSchemasInProcedureCalls() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsSchemasInTableDefinitions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsSchemasInIndexDefinitions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsSchemasInPrivilegeDefinitions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsCatalogsInDataManipulation() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsCatalogsInProcedureCalls() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsCatalogsInTableDefinitions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsCatalogsInIndexDefinitions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsCatalogsInPrivilegeDefinitions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsPositionedDelete() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsPositionedUpdate() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsSelectForUpdate() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsStoredProcedures() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsSubqueriesInComparisons() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsSubqueriesInExists() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsSubqueriesInIns() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsSubqueriesInQuantifieds() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsCorrelatedSubqueries() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsUnion() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsUnionAll() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsOpenCursorsAcrossCommit() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsOpenCursorsAcrossRollback() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsOpenStatementsAcrossCommit() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsOpenStatementsAcrossRollback() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxBinaryLiteralLength() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxCharLiteralLength() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxColumnNameLength() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxColumnsInGroupBy() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxColumnsInIndex() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxColumnsInOrderBy() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxColumnsInSelect() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxColumnsInTable() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxConnections() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxCursorNameLength() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxIndexLength() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxSchemaNameLength() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxProcedureNameLength() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxCatalogNameLength() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxRowSize() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean doesMaxRowSizeIncludeBlobs() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxStatementLength() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxStatements() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxTableNameLength() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxTablesInSelect() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxUserNameLength() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDefaultTransactionIsolation() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsTransactions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsTransactionIsolationLevel(int level) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsDataDefinitionAndDataManipulationTransactions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsDataManipulationTransactionsOnly() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean dataDefinitionCausesTransactionCommit() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean dataDefinitionIgnoredInTransactions() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getProcedures(String catalog, String schemaPattern, String procedureNamePattern) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getProcedureColumns(String catalog, String schemaPattern, String procedureNamePattern, String columnNamePattern) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Map of ClickHouse engine names to JDBC table types
    static final Map<String, String> ENGINE_TO_TABLE_TYPE;

    static {
        Map<String, String> map = new java.util.HashMap<>();
        // Log tables
        map.put("Log", TableType.LOG_TABLE.getTypeName());
        map.put("StripeLog", TableType.LOG_TABLE.getTypeName());
        map.put("TinyLog", TableType.LOG_TABLE.getTypeName());
        // Memory tables
        map.put("Buffer", TableType.MEMORY_TABLE.getTypeName());
        map.put("Memory", TableType.MEMORY_TABLE.getTypeName());
        map.put("Set", TableType.MEMORY_TABLE.getTypeName());
        // Views
        map.put("View", TableType.VIEW.getTypeName());
        map.put("LiveView", TableType.VIEW.getTypeName());
        map.put("MaterializedView", TableType.MATERIALIZED_VIEW.getTypeName());
        map.put("WindowView", TableType.VIEW.getTypeName());
        // Dictionary
        map.put("Dictionary", TableType.DICTIONARY.getTypeName());
        // Remote/External tables
        map.put("AzureBlobStorage", TableType.REMOTE_TABLE.getTypeName());
        map.put("AzureQueue", TableType.REMOTE_TABLE.getTypeName());
        map.put("ArrowFlight", TableType.REMOTE_TABLE.getTypeName());
        map.put("DeltaLake", TableType.REMOTE_TABLE.getTypeName());
        map.put("DeltaLakeAzure", TableType.REMOTE_TABLE.getTypeName());
        map.put("DeltaLakeLocal", TableType.REMOTE_TABLE.getTypeName());
        map.put("DeltaLakeS3", TableType.REMOTE_TABLE.getTypeName());
        map.put("Distributed", TableType.REMOTE_TABLE.getTypeName());
        map.put("GCS", TableType.REMOTE_TABLE.getTypeName());
        map.put("HDFS", TableType.REMOTE_TABLE.getTypeName());
        map.put("Hive", TableType.REMOTE_TABLE.getTypeName());
        map.put("Hudi", TableType.REMOTE_TABLE.getTypeName());
        map.put("Iceberg", TableType.REMOTE_TABLE.getTypeName());
        map.put("IcebergAzure", TableType.REMOTE_TABLE.getTypeName());
        map.put("IcebergHDFS", TableType.REMOTE_TABLE.getTypeName());
        map.put("IcebergLocal", TableType.REMOTE_TABLE.getTypeName());
        map.put("IcebergS3", TableType.REMOTE_TABLE.getTypeName());
        map.put("JDBC", TableType.REMOTE_TABLE.getTypeName());
        map.put("Kafka", TableType.REMOTE_TABLE.getTypeName());
        map.put("MaterializedPostgreSQL", TableType.REMOTE_TABLE.getTypeName());
        map.put("MongoDB", TableType.REMOTE_TABLE.getTypeName());
        map.put("MySQL", TableType.REMOTE_TABLE.getTypeName());
        map.put("NATS", TableType.REMOTE_TABLE.getTypeName());
        map.put("ODBC", TableType.REMOTE_TABLE.getTypeName());
        map.put("OSS", TableType.REMOTE_TABLE.getTypeName());
        map.put("PostgreSQL", TableType.REMOTE_TABLE.getTypeName());
        map.put("RabbitMQ", TableType.REMOTE_TABLE.getTypeName());
        map.put("Redis", TableType.REMOTE_TABLE.getTypeName());
        map.put("S3", TableType.REMOTE_TABLE.getTypeName());
        map.put("S3Queue", TableType.REMOTE_TABLE.getTypeName());
        map.put("URL", TableType.REMOTE_TABLE.getTypeName());
        map.put("YTsaurus", TableType.REMOTE_TABLE.getTypeName());
        // Regular tables (MergeTree family and others)
        map.put("AggregatingMergeTree", TableType.TABLE.getTypeName());
        map.put("Alias", TableType.TABLE.getTypeName());
        map.put("CoalescingMergeTree", TableType.TABLE.getTypeName());
        map.put("CollapsingMergeTree", TableType.TABLE.getTypeName());
        map.put("EmbeddedRocksDB", TableType.TABLE.getTypeName());
        map.put("Executable", TableType.TABLE.getTypeName());
        map.put("ExecutablePool", TableType.TABLE.getTypeName());
        map.put("GraphiteMergeTree", TableType.TABLE.getTypeName());
        map.put("Join", TableType.TABLE.getTypeName());
        map.put("KeeperMap", TableType.TABLE.getTypeName());
        map.put("Merge", TableType.TABLE.getTypeName());
        map.put("MergeTree", TableType.TABLE.getTypeName());
        map.put("ReplacingMergeTree", TableType.TABLE.getTypeName());
        map.put("ReplicatedAggregatingMergeTree", TableType.TABLE.getTypeName());
        map.put("ReplicatedCoalescingMergeTree", TableType.TABLE.getTypeName());
        map.put("ReplicatedCollapsingMergeTree", TableType.TABLE.getTypeName());
        map.put("ReplicatedGraphiteMergeTree", TableType.TABLE.getTypeName());
        map.put("ReplicatedMergeTree", TableType.TABLE.getTypeName());
        map.put("ReplicatedReplacingMergeTree", TableType.TABLE.getTypeName());
        map.put("ReplicatedSummingMergeTree", TableType.TABLE.getTypeName());
        map.put("ReplicatedVersionedCollapsingMergeTree", TableType.TABLE.getTypeName());
        map.put("SummingMergeTree", TableType.TABLE.getTypeName());
        map.put("VersionedCollapsingMergeTree", TableType.TABLE.getTypeName());
        map.put("COSN", TableType.TABLE.getTypeName());
        map.put("SharedAggregatingMergeTree", TableType.TABLE.getTypeName());
        map.put("SharedCoalescingMergeTree", TableType.TABLE.getTypeName());
        map.put("SharedCollapsingMergeTree", TableType.TABLE.getTypeName());
        map.put("SharedGraphiteMergeTree", TableType.TABLE.getTypeName());
        map.put("SharedJoin", TableType.TABLE.getTypeName());
        map.put("SharedMergeTree", TableType.TABLE.getTypeName());
        map.put("SharedReplacingMergeTree", TableType.TABLE.getTypeName());
        map.put("SharedSet", TableType.TABLE.getTypeName());
        map.put("SharedSummingMergeTree", TableType.TABLE.getTypeName());
        map.put("SharedVersionedCollapsingMergeTree", TableType.TABLE.getTypeName());
        // Special
        map.put("TimeSeries", TableType.TABLE.getTypeName());
        map.put("Null", TableType.TABLE.getTypeName());
        map.put("Loop", TableType.TABLE.getTypeName());
        map.put("SQLite", TableType.TABLE.getTypeName());
        map.put("File", TableType.TABLE.getTypeName());
        map.put("FileLog", TableType.TABLE.getTypeName());
        map.put("GenerateRandom", TableType.TABLE.getTypeName());
        map.put("FuzzJSON", TableType.TABLE.getTypeName());
        map.put("FuzzQuery", TableType.TABLE.getTypeName());
        ENGINE_TO_TABLE_TYPE = Collections.unmodifiableMap(map);
    }

    /**
     * Converts engine name to table type. Returns TABLE as default for unknown engines.
     * Unknown engines are mapped to table to let user get them anyway.
     */
    private static String engineToTableType(String engine) {
        if (engine == null) {
            return TableType.TABLE.getTypeName();
        }
        // Check for system tables (engines starting with "System" or "Async")
        if (isSystemTableEngine(engine)) {
            return TableType.SYSTEM_TABLE.getTypeName();
        }
        return ENGINE_TO_TABLE_TYPE.getOrDefault(engine, TableType.TABLE.getTypeName());
    }

    /**
     * Returns set of engines that map to any of the given table types.
     */
    private static Set<String> getEnginesForTableTypes(final Set<String> requestedTypes) {
        return ENGINE_TO_TABLE_TYPE.entrySet().stream().filter(entry -> requestedTypes.contains(entry.getValue())).map(Map.Entry::getKey).collect(Collectors.toSet());
    }

    public static boolean isSystemTableEngine(String engine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final String TABLE_TYPE_COL_IN_GET_TABLES = "TABLE_TYPE";

    private static final Consumer<Map<String, Object>> TABLE_TYPE_MUTATOR = row -> {
        String engine = (String) row.get(TABLE_TYPE_COL_IN_GET_TABLES);
        String tableType;
        if (engine != null && engine.startsWith(TEMPORARY_ENGINE_PREFIX)) {
            tableType = TableType.TEMPORARY_TABLE.getTypeName();
        } else if (isSystemTableEngine(engine)) {
            tableType = TableType.SYSTEM_TABLE.getTypeName();
        } else {
            tableType = engineToTableType(engine);
        }
        row.put(TABLE_TYPE_COL_IN_GET_TABLES, tableType);
    };

    private static final Collection<Consumer<Map<String, Object>>> GET_TABLES_MUTATORS = Collections.singletonList(TABLE_TYPE_MUTATOR);

    @Override
    public ResultSet getTables(String catalog, String schemaPattern, String tableNamePattern, String[] types) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getSchemas() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getCatalogs() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final List<String> TABLE_TYPES_SQL_ARRAY = Arrays.stream(TableType.values()).map(TableType::getTypeName).collect(Collectors.toList());

    @Override
    public ResultSet getTableTypes() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings({ "squid:S2095", "squid:S2077" })
    public ResultSet getColumns(String catalog, String schemaPattern, String tableNamePattern, String columnNamePattern) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String generateSqlTypeSizes(String columnName) {
        StringBuilder sql = new StringBuilder("multiIf(");
        sql.append("character_octet_length IS NOT NULL, character_octet_length, ");
        for (ClickHouseDataType type : ClickHouseDataType.values()) {
            if (type.getByteLength() > 0) {
                sql.append(columnName).append(" == '").append(type.name()).append("', ").append(type.getByteLength()).append(", ");
            }
        }
        sql.append("numeric_precision IS NOT NULL, numeric_precision, ");
        sql.append("0)");
        return sql.toString();
    }

    private static final Consumer<Map<String, Object>> DATA_TYPE_VALUE_FUNCTION = row -> {
        String typeName = (String) row.get("TYPE_NAME");
        SQLType type = JdbcUtils.CLICKHOUSE_TYPE_NAME_TO_SQL_TYPE_MAP.get(typeName);
        if (type == null) {
            try {
                ClickHouseColumn c = ClickHouseColumn.of("v", typeName);
                ClickHouseDataType dt = c.getDataType();
                type = JdbcUtils.convertToSqlType(dt);
            } catch (Exception e) {
                log.error("Failed to convert column data type to SQL type: {}", typeName, e);
                // In case of error, return SQL type 0
                type = JDBCType.OTHER;
            }
        }
        row.put("DATA_TYPE", type.getVendorTypeNumber());
    };

    private static final List<Consumer<Map<String, Object>>> GET_COLUMNS_RS_MUTATORS = Collections.singletonList(DATA_TYPE_VALUE_FUNCTION);

    @Override
    public ResultSet getColumnPrivileges(String catalog, String schema, String table, String columnNamePattern) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getTablePrivileges(String catalog, String schemaPattern, String tableNamePattern) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getBestRowIdentifier(String catalog, String schema, String table, int scope, boolean nullable) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getVersionColumns(String catalog, String schema, String table) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getPrimaryKeys(String catalog, String schema, String table) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getImportedKeys(String catalog, String schema, String table) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getExportedKeys(String catalog, String schema, String table) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getCrossReference(String parentCatalog, String parentSchema, String parentTable, String foreignCatalog, String foreignSchema, String foreignTable) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings({ "squid:S2095" })
    public ResultSet getTypeInfo() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Consumer<Map<String, Object>> NULLABILITY_VALUE_FUNCTION = (row) -> {
        String type = (String) row.get("TYPE_NAME");
        int nullability = java.sql.DatabaseMetaData.typeNoNulls;
        if (type.equals(ClickHouseDataType.Nullable.name()) || type.equals(ClickHouseDataType.Dynamic.name())) {
            nullability = java.sql.DatabaseMetaData.typeNullable;
        }
        row.put("NULLABLE", nullability);
    };

    private static final Consumer<Map<String, Object>> TYPE_INFO_VALUE_FUNCTION = row -> {
        String typeName = (String) row.get("TYPE_NAME");
        SQLType type = JdbcUtils.CLICKHOUSE_TYPE_NAME_TO_SQL_TYPE_MAP.get(typeName);
        if (type == null) {
            try {
                type = JdbcUtils.convertToSqlType(ClickHouseDataType.valueOf(typeName));
            } catch (IllegalArgumentException e) {
                log.error("Unknown type: " + typeName + ". Please check for a new version of the client.");
                type = JDBCType.OTHER;
            } catch (Exception e) {
                log.error("Failed to get SQL type for type: " + typeName, e);
                type = JDBCType.OTHER;
            }
        }
        row.put("DATA_TYPE", type.getVendorTypeNumber());
    };

    private static final List<Consumer<Map<String, Object>>> GET_TYPE_INFO_MUTATORS = Arrays.asList(TYPE_INFO_VALUE_FUNCTION, NULLABILITY_VALUE_FUNCTION);

    private static final String DATA_TYPE_INFO_SQL = getDataTypeInfoSql();

    private static String getDataTypeInfoSql() {
        StringBuilder sql = new StringBuilder("SELECT " + "name AS TYPE_NAME, " + // placeholder for data type int value
        "CAST(0 as Int32) AS DATA_TYPE, " + "CAST(attrs.c2 AS Nullable(Int32)) AS PRECISION, " + "CAST(NULL as Nullable(String)) AS LITERAL_PREFIX, " + "CAST(NULL as Nullable(String)) AS LITERAL_SUFFIX, " + "CAST(NULL as Nullable(String)) AS CREATE_PARAMS, " + // placeholder for int value
        "CAST(0 AS Int16) AS NULLABLE, " + "CAST(not(dt.case_insensitive) AS Boolean) AS CASE_SENSITIVE, " + java.sql.DatabaseMetaData.typeSearchable + "::Int16 AS SEARCHABLE, " + "CAST( not(attrs.c3) AS Boolean) AS UNSIGNED_ATTRIBUTE, " + "false AS FIXED_PREC_SCALE, " + "false AS AUTO_INCREMENT, " + "if(empty(alias_to), name, alias_to) AS LOCAL_TYPE_NAME, " + "CAST(attrs.c4 AS Nullable(Int16)) AS MINIMUM_SCALE, " + "CAST(attrs.c5 AS Nullable(Int16)) AS MAXIMUM_SCALE, " + "CAST(0 AS Nullable(Int32)) AS SQL_DATA_TYPE, " + "CAST(0 AS Nullable(Int32)) AS SQL_DATETIME_SUB, " + "CAST(0 AS Nullable(Int32)) AS NUM_PREC_RADIX " + "FROM system.data_type_families dt " + " LEFT JOIN (SELECT * FROM VALUES ( ");
        for (ClickHouseDataType type : ClickHouseDataType.values()) {
            sql.append("(").append('\'').append(type.name()).append(// c1
            "',").append(type.getMaxPrecision()).append(// c2
            ',').append(type.isSigned()).append(// c3
            ',').append(type.getMinScale()).append(// c4
            ',').append(// c5
            type.getMaxScale()).append("),");
        }
        sql.setLength(sql.length() - 1);
        sql.append(") ");
        sql.append(") as attrs ON (dt.name = attrs.c1)").append(" WHERE alias_to == ''");
        sql.append("  ORDER BY name");
        return sql.toString();
    }

    @Override
    public ResultSet getIndexInfo(String catalog, String schema, String table, boolean unique, boolean approximate) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsResultSetType(int type) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsResultSetConcurrency(int type, int concurrency) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean ownUpdatesAreVisible(int type) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean ownDeletesAreVisible(int type) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean ownInsertsAreVisible(int type) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean othersUpdatesAreVisible(int type) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean othersDeletesAreVisible(int type) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean othersInsertsAreVisible(int type) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updatesAreDetected(int type) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean deletesAreDetected(int type) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean insertsAreDetected(int type) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsBatchUpdates() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getUDTs(String catalog, String schemaPattern, String typeNamePattern, int[] types) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Connection getConnection() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsSavepoints() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsNamedParameters() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsMultipleOpenResults() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsGetGeneratedKeys() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getSuperTypes(String catalog, String schemaPattern, String typeNamePattern) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getSuperTables(String catalog, String schemaPattern, String tableNamePattern) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getAttributes(String catalog, String schemaPattern, String typeNamePattern, String attributeNamePattern) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsResultSetHoldability(int holdability) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getResultSetHoldability() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDatabaseMajorVersion() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDatabaseMinorVersion() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getJDBCMajorVersion() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getJDBCMinorVersion() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSQLStateType() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean locatorsUpdateCopy() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsStatementPooling() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RowIdLifetime getRowIdLifetime() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getSchemas(String catalog, String schemaPattern) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsStoredFunctionsUsingCallSyntax() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean autoCommitFailureClosesAllResultSets() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final String CLIENT_INFO_PROPERTIES_SQL = getClientInfoPropertiesSql();

    private static String getClientInfoPropertiesSql() {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT c1 as NAME, c2 as MAX_LEN, c3 as DEFAULT_VALUE, c4 as DESCRIPTION FROM VALUES (");
        Arrays.stream(ClientInfoProperties.values()).forEach(p -> {
            sql.append("('").append(p.getKey()).append("', ");
            sql.append(p.getMaxValue()).append(", ");
            sql.append("'").append(p.getDefaultValue()).append("', ");
            sql.append("'").append(p.getDescription()).append("'), ");
        });
        sql.setLength(sql.length() - 2);
        sql.append(")");
        return sql.toString();
    }

    @Override
    public ResultSet getClientInfoProperties() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getFunctions(String catalog, String schemaPattern, String functionNamePattern) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getFunctionColumns(String catalog, String schemaPattern, String functionNamePattern, String columnNamePattern) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSet getPseudoColumns(String catalog, String schemaPattern, String tableNamePattern, String columnNamePattern) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generatedKeyAlwaysReturned() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getMaxLogicalLobSize() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsRefCursors() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
