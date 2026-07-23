package com.clickhouse.client.api.data_formats;

import com.clickhouse.client.api.data_formats.internal.SerializerUtils;
import com.clickhouse.client.api.metadata.TableSchema;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseFormat;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;

/**
 * This class is intended to help writing data in row binary format.
 * It handles Nullable and Defaults.
 * It implements record and commit approach row-by-row. It means that data is not written immediately but it is stored
 * until {@link #commitRow()} is called.
 * <p>
 * Experimental API
 */
public class RowBinaryFormatWriter implements ClickHouseBinaryFormatWriter {

    private final OutputStream out;

    private final TableSchema tableSchema;

    private final Object[] row;

    private final boolean defaultSupport;

    private int rowCount = 0;

    // indicates if at least one value was written to a row
    private boolean rowStarted = false;

    public RowBinaryFormatWriter(OutputStream out, TableSchema tableSchema, ClickHouseFormat format) {
        if (format != ClickHouseFormat.RowBinary && format != ClickHouseFormat.RowBinaryWithDefaults) {
            throw new IllegalArgumentException("Only RowBinary and RowBinaryWithDefaults are supported");
        }
        this.out = out;
        this.tableSchema = tableSchema;
        this.row = new Object[tableSchema.getColumns().size()];
        this.defaultSupport = format == ClickHouseFormat.RowBinaryWithDefaults;
    }

    @Override
    public OutputStream getOutputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRowCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseFormat getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clearRow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setValue(String column, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setValue(int colIndex, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void commitRow() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setByte(String column, byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setByte(int colIndex, byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setShort(String column, short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setShort(int colIndex, short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInteger(String column, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInteger(int colIndex, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLong(String column, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLong(int colIndex, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBigInteger(int colIndex, BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBigInteger(String column, BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFloat(int colIndex, float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFloat(String column, float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDouble(int colIndex, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDouble(String column, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBigDecimal(int colIndex, BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBigDecimal(String column, BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBoolean(int colIndex, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBoolean(String column, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setString(String column, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setString(int colIndex, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDate(String column, LocalDate value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDate(int colIndex, LocalDate value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDateTime(String column, LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDateTime(int colIndex, LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDateTime(String column, ZonedDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDateTime(int colIndex, ZonedDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setList(String column, List<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setList(int colIndex, List<?> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInputStream(int colIndex, InputStream in, long len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInputStream(String column, InputStream in, long len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setReader(int colIndex, Reader reader, long len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setReader(String column, Reader reader, long len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class InputStreamHolder {

        final InputStream stream;

        final long length;

        InputStreamHolder(InputStream stream, long length) {
            this.stream = stream;
            this.length = length;
        }
    }

    private static class ReaderHolder {

        final Reader read;

        final long length;

        ReaderHolder(Reader reader, long length) {
            this.read = reader;
            this.length = length;
        }
    }
}
