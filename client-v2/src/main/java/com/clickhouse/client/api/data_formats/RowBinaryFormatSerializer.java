package com.clickhouse.client.api.data_formats;

import com.clickhouse.client.api.data_formats.internal.SerializerUtils;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.format.BinaryStreamUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/**
 * This class is intended to be used for very precise data serializations.
 * It is an auxiliary class to handle only low level write operations.
 * <p>
 * Experimental API
 */
public class RowBinaryFormatSerializer {

    private OutputStream out;

    public RowBinaryFormatSerializer(OutputStream out) {
        this.out = out;
    }

    public void writeNull() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeNotNull() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDefault() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt8(byte value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeUInt8(short value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt16(short value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeUInt16(int value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt32(int value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeUInt32(long value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt64(long value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeUInt64(BigInteger value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt128(BigInteger value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeUInt128(BigInteger value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt256(BigInteger value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeUInt256(BigInteger value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBool(boolean value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeFloat32(float value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeFloat64(double value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDecimal(BigDecimal value, int precision, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDecimal32(BigDecimal value, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDecimal64(BigDecimal value, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDecimal128(BigDecimal value, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDecimal256(BigDecimal value, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeString(String value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeFixedString(String value, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDate(ZonedDateTime value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDate32(ZonedDateTime value, ZoneId targetTz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDateTime(ZonedDateTime value, ZoneId targetTz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDateTime64(ZonedDateTime value, int scale, ZoneId targetTz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDateTime32(OffsetDateTime value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDateTime64(OffsetDateTime value, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDateTime32(Instant value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDateTime64(Instant value, int scale) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeEnum8(byte value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeEnum16(short value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeUUID(long leastSignificantBits, long mostSignificantBits) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeIPV4Address(Inet4Address value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeIPV6Address(Inet6Address value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean writeValuePreamble(OutputStream out, boolean defaultsSupport, ClickHouseColumn column, Object value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean writeValuePreamble(OutputStream out, boolean defaultsSupport, Object value, boolean isNullable, ClickHouseDataType dataType, boolean hasDefault, String column) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeSize(OutputStream out, long size) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
