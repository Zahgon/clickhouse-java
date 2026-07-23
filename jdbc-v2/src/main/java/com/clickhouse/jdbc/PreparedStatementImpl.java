package com.clickhouse.jdbc;

import com.clickhouse.client.api.DataTypeUtils;
import com.clickhouse.client.api.metadata.TableSchema;
import com.clickhouse.client.api.sql.SQLUtils;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.Tuple;
import com.clickhouse.jdbc.internal.ExceptionUtils;
import com.clickhouse.jdbc.internal.JdbcUtils;
import com.clickhouse.jdbc.internal.ParsedPreparedStatement;
import com.clickhouse.jdbc.metadata.ParameterMetaDataImpl;
import com.clickhouse.jdbc.metadata.ResultSetMetaDataImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.InetAddress;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.sql.Array;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Date;
import java.sql.JDBCType;
import java.sql.NClob;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.sql.SQLType;
import java.sql.SQLXML;
import java.sql.Statement;
import java.sql.Struct;
import java.sql.Time;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PreparedStatementImpl extends StatementImpl implements PreparedStatement, JdbcV2Wrapper {

    private static final Logger LOG = LoggerFactory.getLogger(PreparedStatementImpl.class);

    protected final Calendar defaultCalendar;

    private final String originalSql;

    // temp value holder (set can be called > once)
    private final String[] values;

    // composed value statements
    private final List<StringBuilder> batchValues;

    private final ParsedPreparedStatement parsedPreparedStatement;

    private final boolean insertStmtWithValues;

    private final String valueListTmpl;

    private final int[] paramPositionsInDataClause;

    private final int argCount;

    private final ParameterMetaData parameterMetaData;

    private ResultSetMetaData resultSetMetaData = null;

    public PreparedStatementImpl(ConnectionImpl connection, String sql, ParsedPreparedStatement parsedStatement) throws SQLException {
        super(connection);
        // PreparedStatement is poolable by default
        this.isPoolable = true;
        this.originalSql = sql;
        this.parsedPreparedStatement = parsedStatement;
        this.argCount = parsedStatement.getArgCount();
        this.defaultCalendar = connection.defaultCalendar;
        this.values = new String[argCount];
        this.parameterMetaData = new ParameterMetaDataImpl(this.values.length);
        int valueListStartPos = parsedStatement.getAssignValuesListStartPosition();
        int valueListStopPos = parsedStatement.getAssignValuesListStopPosition();
        if (parsedStatement.getAssignValuesGroups() == 1 && valueListStartPos > -1 && valueListStopPos > -1) {
            int[] positions = parsedStatement.getParamPositions();
            paramPositionsInDataClause = new int[argCount];
            for (int i = 0; i < argCount; i++) {
                int p = positions[i] - valueListStartPos;
                paramPositionsInDataClause[i] = p;
            }
            valueListTmpl = originalSql.substring(valueListStartPos, valueListStopPos + 1);
            insertStmtWithValues = true;
            batchValues = new ArrayList<>();
        } else {
            paramPositionsInDataClause = new int[0];
            batchValues = Collections.emptyList();
            valueListTmpl = "";
            insertStmtWithValues = false;
        }
    }

    private String buildSQL() throws SQLException {
        StringBuilder compiledSql = new StringBuilder(originalSql);
        int posOffset = 0;
        int[] positions = parsedPreparedStatement.getParamPositions();
        for (int i = 0; i < argCount; i++) {
            int p = positions[i] + posOffset;
            String val = values[i];
            if (val == null) {
                throw new SQLException("Parameter at position '" + (i + 1) + "' is not set");
            }
            compiledSql.replace(p, p + 1, val);
            posOffset += val.length() - 1;
        }
        return compiledSql.toString();
    }

    @Override
    public ResultSet executeQuery() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int executeUpdate() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNull(int parameterIndex, int sqlType) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBoolean(int parameterIndex, boolean x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setByte(int parameterIndex, byte x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setShort(int parameterIndex, short x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInt(int parameterIndex, int x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLong(int parameterIndex, long x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFloat(int parameterIndex, float x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDouble(int parameterIndex, double x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBigDecimal(int parameterIndex, BigDecimal x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setString(int parameterIndex, String x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBytes(int parameterIndex, byte[] x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDate(int parameterIndex, Date x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTime(int parameterIndex, Time x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTimestamp(int parameterIndex, Timestamp x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAsciiStream(int parameterIndex, InputStream x, int length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setUnicodeStream(int parameterIndex, InputStream x, int length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBinaryStream(int parameterIndex, InputStream x, int length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clearParameters() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int getParametersCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setObject(int parameterIndex, Object x, int targetSqlType) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setObject(int parameterIndex, Object x, int targetSqlType, int scaleOrLength) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setObject(int parameterIndex, Object x, SQLType targetSqlType) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setObject(int parameterIndex, Object x, SQLType targetSqlType, int scaleOrLength) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setObject(int parameterIndex, Object x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean execute() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addBatch() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int[] executeBatch() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long[] executeLargeBatch() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<Integer> executeBatchImpl() throws SQLException {
        List<Integer> results;
        if (insertStmtWithValues) {
            results = executeInsertBatch();
        } else {
            results = new ArrayList<>();
            for (String sql : batch) {
                results.add((int) executeUpdateImpl(sql, localSettings));
            }
        }
        clearBatch();
        return results;
    }

    @Override
    public void clearBatch() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<Integer> executeInsertBatch() throws SQLException {
        StringBuilder insertSql = new StringBuilder(originalSql.substring(0, parsedPreparedStatement.getAssignValuesListStartPosition()));
        for (StringBuilder valuesList : batchValues) {
            insertSql.append(valuesList).append(',');
        }
        insertSql.setLength(insertSql.length() - 1);
        int updateCount = (int) super.executeUpdateImpl(insertSql.toString(), localSettings);
        if (updateCount == batchValues.size()) {
            return Collections.nCopies(batchValues.size(), 1);
        } else {
            return Collections.nCopies(batchValues.size(), Statement.SUCCESS_NO_INFO);
        }
    }

    @Override
    public void setCharacterStream(int parameterIndex, Reader x, int length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRef(int parameterIndex, Ref x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBlob(int parameterIndex, Blob x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setClob(int parameterIndex, Clob x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setArray(int parameterIndex, Array x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResultSetMetaData getMetaData() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final String NULL_LITERAL = "NULL";

    private static final Pattern REPLACE_Q_MARK_PATTERN = Pattern.compile("(\"[^\"]*\"|`[^`]*`|'[^']*')|(\\?)");

    public static String replaceQuestionMarks(String sql, final String replacement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDate(int parameterIndex, Date x, Calendar cal) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTime(int parameterIndex, Time x, Calendar cal) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTimestamp(int parameterIndex, Timestamp x, Calendar cal) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNull(int parameterIndex, int sqlType, String typeName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setURL(int parameterIndex, URL x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ParameterMetaData getParameterMetaData() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRowId(int parameterIndex, RowId x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNString(int parameterIndex, String x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNCharacterStream(int parameterIndex, Reader x, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNClob(int parameterIndex, NClob x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setClob(int parameterIndex, Reader x, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBlob(int parameterIndex, InputStream x, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNClob(int parameterIndex, Reader x, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSQLXML(int parameterIndex, SQLXML x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAsciiStream(int parameterIndex, InputStream x, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBinaryStream(int parameterIndex, InputStream x, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCharacterStream(int parameterIndex, Reader x, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAsciiStream(int parameterIndex, InputStream x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBinaryStream(int parameterIndex, InputStream x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCharacterStream(int parameterIndex, Reader x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNCharacterStream(int parameterIndex, Reader x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setClob(int parameterIndex, Reader x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBlob(int parameterIndex, InputStream x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNClob(int parameterIndex, Reader x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long executeLargeUpdate() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void addBatch(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean execute(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean execute(String sql, int autoGeneratedKeys) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean execute(String sql, int[] columnIndexes) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean execute(String sql, String[] columnNames) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long executeLargeUpdate(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long executeLargeUpdate(String sql, int autoGeneratedKeys) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long executeLargeUpdate(String sql, int[] columnIndexes) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long executeLargeUpdate(String sql, String[] columnNames) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final ResultSet executeQuery(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int executeUpdate(String sql) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int executeUpdate(String sql, int autoGeneratedKeys) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int executeUpdate(String sql, int[] columnIndexes) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int executeUpdate(String sql, String[] columnNames) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String encodeObject(Object x) throws SQLException {
        return encodeObject(x, null);
    }

    private static final char QUOTE = '\'';

    private static final char O_BRACKET = '[';

    private static final char C_BRACKET = ']';

    private String encodeObject(Object x, Long length) throws SQLException {
        LOG.trace("Encoding object: {}", x);
        try {
            if (x == null) {
                return "NULL";
            } else if (x instanceof String) {
                return QUOTE + SQLUtils.escapeSingleQuotes((String) x) + QUOTE;
            } else if (x instanceof Boolean) {
                return (Boolean) x ? "1" : "0";
            } else if (x instanceof Date) {
                return QUOTE + DataTypeUtils.DATE_FORMATTER.format(((Date) x).toLocalDate()) + QUOTE;
            } else if (x instanceof LocalDate) {
                return QUOTE + DataTypeUtils.DATE_FORMATTER.format((LocalDate) x) + QUOTE;
            } else if (x instanceof Time) {
                return QUOTE + DataTypeUtils.TIME_FORMATTER.format(((Time) x).toLocalTime()) + QUOTE;
            } else if (x instanceof LocalTime) {
                return QUOTE + DataTypeUtils.TIME_WITH_NANOS_FORMATTER.format((LocalTime) x) + QUOTE;
            } else if (x instanceof Timestamp) {
                return QUOTE + DataTypeUtils.DATE_TIME_WITH_OPTIONAL_NANOS.format(((Timestamp) x).toLocalDateTime()) + QUOTE;
            } else if (x instanceof LocalDateTime) {
                return "fromUnixTimestamp64Nano(" + DataTypeUtils.toUnixTimestampString((LocalDateTime) x, defaultCalendar.getTimeZone()) + ")";
            } else if (x instanceof OffsetDateTime) {
                return encodeObject(((OffsetDateTime) x).toInstant());
            } else if (x instanceof ZonedDateTime) {
                return encodeObject(((ZonedDateTime) x).toInstant());
            } else if (x instanceof Instant) {
                return "fromUnixTimestamp64Nano(" + DataTypeUtils.toUnixTimestampString((Instant) x) + ")";
            } else if (x instanceof Duration) {
                return QUOTE + DataTypeUtils.durationToTimeString((Duration) x, 9) + QUOTE;
            } else if (x instanceof InetAddress) {
                return QUOTE + ((InetAddress) x).getHostAddress() + QUOTE;
            } else if (x instanceof byte[]) {
                return JdbcUtils.convertToUnhexExpression((byte[]) x);
            } else if (x instanceof java.sql.Array) {
                com.clickhouse.jdbc.types.Array array = (com.clickhouse.jdbc.types.Array) x;
                int nestedLevel = Math.max(1, array.getNestedLevel());
                return encodeArray((Object[]) array.getArray(), nestedLevel, array.getBaseDataType());
            } else if (x instanceof Object[]) {
                StringBuilder arrayString = new StringBuilder();
                arrayString.append(O_BRACKET);
                appendArrayElements((Object[]) x, arrayString);
                arrayString.append(C_BRACKET);
                return arrayString.toString();
            } else if (x.getClass().isArray()) {
                StringBuilder listString = new StringBuilder();
                listString.append(O_BRACKET);
                if (x.getClass().getComponentType().isPrimitive()) {
                    int len = java.lang.reflect.Array.getLength(x);
                    for (int i = 0; i < len; i++) {
                        listString.append(encodeObject(java.lang.reflect.Array.get(x, i))).append(',');
                    }
                    if (len > 0) {
                        listString.setLength(listString.length() - 1);
                    }
                } else {
                    appendArrayElements((Object[]) x, listString);
                }
                listString.append(C_BRACKET);
                return listString.toString();
            } else if (x instanceof Collection) {
                StringBuilder listString = new StringBuilder();
                listString.append(O_BRACKET);
                Collection<?> collection = (Collection<?>) x;
                for (Object item : collection) {
                    listString.append(encodeObject(item)).append(',');
                }
                if (!collection.isEmpty()) {
                    listString.setLength(listString.length() - 1);
                }
                listString.append(C_BRACKET);
                return listString.toString();
            } else if (x instanceof Map) {
                Map<?, ?> tmpMap = (Map<?, ?>) x;
                StringBuilder mapString = new StringBuilder();
                mapString.append('{');
                for (Object key : tmpMap.keySet()) {
                    mapString.append(encodeObject(key)).append(": ").append(encodeObject(tmpMap.get(key))).append(',');
                }
                if (!tmpMap.isEmpty()) {
                    mapString.setLength(mapString.length() - 1);
                }
                mapString.append('}');
                return mapString.toString();
            } else if (x instanceof Reader) {
                return encodeCharacterStream((Reader) x, length);
            } else if (x instanceof InputStream) {
                return encodeCharacterStream((InputStream) x, length);
            } else if (x instanceof Tuple) {
                return encodeTuple(((Tuple) x).getValues());
            } else if (x instanceof Struct) {
                return encodeTuple(((Struct) x).getAttributes());
            } else if (x instanceof UUID) {
                return QUOTE + ((UUID) x).toString() + QUOTE;
            }
            //Escape single quotes
            return SQLUtils.escapeSingleQuotes(x.toString());
        } catch (Exception e) {
            LOG.error("Error encoding object", e);
            throw new SQLException("Error encoding object", ExceptionUtils.SQL_STATE_SQL_ERROR, e);
        }
    }

    private void appendArrayElements(Object[] array, StringBuilder sb) throws SQLException {
        appendArrayElements(array, sb, null);
    }

    private void appendArrayElements(Object[] array, StringBuilder sb, ClickHouseDataType elementType) throws SQLException {
        if (array == null) {
            return;
        }
        for (Object item : array) {
            if (elementType == ClickHouseDataType.Tuple && item != null && item.getClass().isArray()) {
                sb.append(encodeTuple((Object[]) item));
            } else {
                sb.append(encodeObject(item)).append(',');
            }
        }
        if (array.length > 0) {
            sb.setLength(sb.length() - 1);
        }
    }

    public String encodeArray(Object[] elements, int levels, ClickHouseDataType elementType) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isTupleType(ClickHouseDataType type) {
        return type == ClickHouseDataType.Tuple || type == ClickHouseDataType.Point;
    }

    private static final class ArrayProcessingCursor {

        // current array
        Object[] array;

        // processing position
        int pos;

        int level;

        boolean arrayAsTuple = false;

        boolean arrayObjAsTuple = false;

        public ArrayProcessingCursor(Object[] array, int pos, int level) {
            this.array = array;
            this.pos = pos;
            this.level = level;
        }
    }

    private String encodeTuple(Object[] array) throws SQLException {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        if (array != null) {
            appendArrayElements(array, sb);
        }
        sb.append(')');
        return sb.toString();
    }

    private static String encodeCharacterStream(InputStream stream, Long length) throws SQLException {
        return encodeCharacterStream(new InputStreamReader(stream, StandardCharsets.UTF_8), length);
    }

    private static String encodeCharacterStream(Reader reader, Long length) throws SQLException {
        if (reader == null) {
            throw new SQLException("Source cannot be null");
        }
        StringBuilder sb = new StringBuilder();
        try {
            char[] buffer = new char[1024];
            int len;
            while ((len = reader.read(buffer)) != -1) {
                sb.append(buffer, 0, len);
            }
            reader.close();
        } catch (IOException e) {
            LOG.error("Error reading string from input stream", e);
            throw new SQLException("Error reading string from input stream", ExceptionUtils.SQL_STATE_SQL_ERROR, e);
        }
        if (length == null) {
            return "'" + SQLUtils.escapeSingleQuotes(sb.toString()) + "'";
        } else {
            return "'" + SQLUtils.escapeSingleQuotes(sb.substring(0, length.intValue())) + "'";
        }
    }

    private void isValidForTargetType(Object value, int targetType) throws SQLException {
        if (value == null) {
            // NULL is handled in encoding and server checks if value can be NULL
            return;
        }
        Class<?> vClass = value.getClass();
        // Here we validate only specific types
        switch(targetType) {
            case Types.DATE:
                if (vClass == LocalDate.class || vClass == java.sql.Date.class) {
                    return;
                }
                break;
            case Types.TIME:
            case Types.TIME_WITH_TIMEZONE:
                if (vClass == LocalTime.class || vClass == java.sql.Time.class || vClass == LocalDateTime.class || vClass == ZonedDateTime.class) {
                    return;
                }
                break;
            case Types.TIMESTAMP:
            case Types.TIMESTAMP_WITH_TIMEZONE:
                if (vClass == Timestamp.class || vClass == LocalDateTime.class || vClass == ZonedDateTime.class || vClass == OffsetDateTime.class) {
                    return;
                }
                break;
            default:
                return;
        }
        throw new SQLException("Cannot convert value of type " + value.getClass() + " to SQL type " + JDBCType.valueOf(targetType));
    }
}
