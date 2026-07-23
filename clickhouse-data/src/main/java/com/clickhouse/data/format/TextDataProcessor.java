package com.clickhouse.data.format;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import com.clickhouse.data.ClickHouseByteBuffer;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseDeserializer;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHouseSerializer;
import com.clickhouse.data.ClickHouseValue;

@Deprecated
public interface TextDataProcessor {

    static class TextSerDe implements ClickHouseDeserializer, ClickHouseSerializer {

        private static final Map<String, TextSerDe> cache = new ConcurrentHashMap<>();

        public static final TextSerDe of(byte escapeChar, byte recordSeparator, byte valueSeparator, String nullValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // TODO what about quotes?
        private final byte escapeChar;

        private final byte recordSeparator;

        private final byte valueSeparator;

        private final byte[] nullValue;

        protected int read(byte[] bytes, int position, int limit, byte stopChar) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TextSerDe(String str) {
            byte[] bytes = ClickHouseChecker.nonNull(str, "String").getBytes(StandardCharsets.UTF_8);
            if (bytes.length < 3) {
                throw new IllegalArgumentException("Expect a string with at least 3 characters: 1) escape-character; 2) record seperator; 3) value separator");
            }
            this.escapeChar = bytes[0];
            this.recordSeparator = bytes[1];
            this.valueSeparator = bytes[2];
            if (this.recordSeparator == (byte) 0) {
                throw new IllegalArgumentException("Record separator must be specified and it should never be 0x00");
            }
            this.nullValue = Arrays.copyOfRange(bytes, 3, bytes.length);
        }

        public TextSerDe(byte escapeChar, byte recordSeparator, byte valueSeparator, String nullValue) {
            this.escapeChar = escapeChar;
            this.recordSeparator = recordSeparator;
            this.valueSeparator = valueSeparator;
            this.nullValue = nullValue == null ? new byte[0] : nullValue.getBytes(StandardCharsets.UTF_8);
        }

        public byte getRecordSeparator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public byte getValueSeparator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean hasEscapeCharacter() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean hasValueSeparator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected int readRecord(byte[] bytes, int position, int limit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected int readValue(byte[] bytes, int position, int limit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected ClickHouseByteBuffer readBuffer(ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ClickHouseValue deserializeBinary(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseValue deserialize(ClickHouseValue ref, ClickHouseInputStream input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void serializeBinary(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void serialize(ClickHouseValue value, ClickHouseOutputStream output) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static TextSerDe getTextSerDe(ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
