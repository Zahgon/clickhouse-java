package com.clickhouse.jdbc;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Date;
import java.sql.JDBCType;
import java.sql.Time;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.ClickHouseUtils;

/**
 * This class defines mappings among {@link Types}, {@link JDBCType},
 * {@link ClickHouseDataType}, {@link ClickHouseColumn}, and {@link Class}. It
 * does not impact serialization and deserialization, which is handled
 * separately by {@link com.clickhouse.data.ClickHouseDataProcessor}.
 */
@Deprecated
public class JdbcTypeMapping {

    static final class AnsiTypeMapping extends JdbcTypeMapping {

        static String toAnsiSqlType(ClickHouseDataType dataType, int precision, int scale, TimeZone tz) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static String toAnsiSqlType(ClickHouseColumn column, StringBuilder builder) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected int getSqlType(Class<?> javaClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toNativeType(ClickHouseColumn column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int toSqlType(ClickHouseColumn column, Map<String, Class<?>> typeMap) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Inner class for static initialization.
     */
    static final class InstanceHolder {

        private static final JdbcTypeMapping defaultMapping = ClickHouseUtils.getService(JdbcTypeMapping.class, JdbcTypeMapping::new);

        private static final JdbcTypeMapping ansiMapping = new AnsiTypeMapping();

        private InstanceHolder() {
        }
    }

    public static JdbcTypeMapping getDefaultMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JdbcTypeMapping getAnsiMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Class<?> getCustomJavaClass(ClickHouseColumn column, Map<String, Class<?>> typeMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseDataType getDataType(int sqlType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getSqlType(Class<?> javaClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseColumn toColumn(JDBCType jdbcType, int scaleOrLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseColumn toColumn(int sqlType, int scaleOrLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> toJavaClass(ClickHouseColumn column, Map<String, Class<?>> typeMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toNativeType(ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int toSqlType(ClickHouseColumn column, Map<String, Class<?>> typeMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
