package com.clickhouse.jdbc;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Date;
import java.sql.NClob;
import java.sql.PreparedStatement;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.SQLException;
import java.sql.SQLXML;
import java.sql.Time;
import java.sql.Timestamp;
import java.sql.Types;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.format.BinaryStreamUtils;

@Deprecated
public interface ClickHousePreparedStatement extends PreparedStatement {

    @Override
    default void setNull(int parameterIndex, int sqlType) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setBoolean(int parameterIndex, boolean x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setDate(int parameterIndex, Date x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setTime(int parameterIndex, Time x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setTimestamp(int parameterIndex, Timestamp x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setAsciiStream(int parameterIndex, InputStream x, int length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setUnicodeStream(int parameterIndex, InputStream x, int length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setBinaryStream(int parameterIndex, InputStream x, int length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setObject(int parameterIndex, Object x, int targetSqlType) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setCharacterStream(int parameterIndex, Reader reader, int length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setRef(int parameterIndex, Ref x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setBlob(int parameterIndex, Blob x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setClob(int parameterIndex, Clob x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ResultSetMetaData getMetaData() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResultSetMetaData describeQueryResult() throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setURL(int parameterIndex, URL x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setRowId(int parameterIndex, RowId x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setNString(int parameterIndex, String value) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setNCharacterStream(int parameterIndex, Reader value, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setNClob(int parameterIndex, NClob value) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setClob(int parameterIndex, Reader reader, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setBlob(int parameterIndex, InputStream inputStream, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setNClob(int parameterIndex, Reader reader, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setSQLXML(int parameterIndex, SQLXML xmlObject) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setAsciiStream(int parameterIndex, InputStream x, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setBinaryStream(int parameterIndex, InputStream x, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setCharacterStream(int parameterIndex, Reader reader, long length) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setAsciiStream(int parameterIndex, InputStream x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setBinaryStream(int parameterIndex, InputStream x) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setCharacterStream(int parameterIndex, Reader reader) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setNCharacterStream(int parameterIndex, Reader value) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setClob(int parameterIndex, Reader reader) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setBlob(int parameterIndex, InputStream inputStream) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void setNClob(int parameterIndex, Reader reader) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
