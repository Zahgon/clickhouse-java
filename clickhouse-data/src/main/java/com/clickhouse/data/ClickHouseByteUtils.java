package com.clickhouse.data;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

@Deprecated
public final class ClickHouseByteUtils {

    // partial class
    private static final ByteUtils BU = new ByteUtils(ByteOrder.LITTLE_ENDIAN);

    private static int indexOfFull(byte[] bytes, int bpos, int blen, byte[] search, int spos, int slen) {
        outer: for (int i = bpos, len = bpos + blen - slen + 1; i < len; i++) {
            // NOSONAR
            for (int j = 0, l = slen; j < l; j++) {
                if (bytes[i + j] != search[j + spos]) {
                    continue outer;
                }
            }
            return i;
        }
        return -1;
    }

    private static int indexOfPartial(byte[] bytes, int bpos, int blen, byte[] search, int spos, int slen) {
        int matchedPos = -1;
        outer: for (int i = bpos, len = bpos + blen; i < len; i++) {
            // NOSONAR
            for (int j = 0, l = Math.min(slen, len - i); j < l; j++) {
                if (bytes[i + j] != search[j + spos]) {
                    matchedPos = -1;
                    continue outer;
                } else if (matchedPos == -1) {
                    matchedPos = i;
                }
            }
            return i;
        }
        return matchedPos;
    }

    public static boolean equals(byte[] a, int aFromIndex, int aToIndex, byte[] b, int bFromIndex, int bToIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static short getInt16(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setInt16(byte[] bytes, int offset, short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getInt32(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setInt32(byte[] bytes, int offset, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getInt64(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setInt64(byte[] bytes, int offset, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float getFloat32(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setFloat32(byte[] bytes, int offset, float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double getFloat64(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setFloat64(byte[] bytes, int offset, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] getOrCopy(ByteBuffer buffer, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int indexOf(byte[] bytes, byte[] search) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int indexOf(byte[] bytes, int bpos, int blen, byte[] search, int spos, int slen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int indexOf(byte[] bytes, int bpos, int blen, byte[] search, int spos, int slen, boolean partial) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getVarIntSize(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getVarLongSize(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getVarInt(ByteBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setVarInt(ByteBuffer buffer, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readVarInt(InputStream input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeVarInt(OutputStream output, long value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ClickHouseByteUtils() {
    }
}
