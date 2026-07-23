package com.clickhouse.jdbc;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import com.clickhouse.client.ClickHouseClient;
import com.clickhouse.client.ClickHouseConfig;
import com.clickhouse.client.ClickHouseException;
import com.clickhouse.client.ClickHouseNode;
import com.clickhouse.client.ClickHouseRequest;
import com.clickhouse.client.ClickHouseResponse;
import com.clickhouse.client.ClickHouseRequest.Mutation;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.data.ClickHouseByteBuffer;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataProcessor;
import com.clickhouse.data.ClickHouseDataStreamFactory;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.data.ClickHouseDeserializer;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.data.ClickHouseOutputStream;
import com.clickhouse.data.ClickHouseRecord;
import com.clickhouse.data.ClickHouseSerializer;
import com.clickhouse.data.ClickHouseValue;
import com.clickhouse.data.format.BinaryStreamUtils;
import com.clickhouse.data.value.ClickHouseByteValue;
import com.clickhouse.data.value.ClickHouseLongValue;
import com.clickhouse.data.value.ClickHouseStringValue;
import com.clickhouse.jdbc.internal.ClickHouseConnectionImpl;

@Deprecated
public final class Main {

    public static class Pojo {

        private byte b;

        private long l;

        private BigDecimal d;

        private LocalDateTime t;

        private long[] a;

        private List<?> p;

        private Object[][] n;

        private Object j;

        public void setByte(byte b) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public byte getByte() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setLong(long l) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getLong() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setDecimal(BigDecimal d) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BigDecimal getDecimal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setDateTime(LocalDateTime t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public LocalDateTime getDateTime() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setArray(long[] a) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long[] getArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setTuple(List<?> p) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<?> getTuple() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setNested(Object[][] n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object[][] getNested() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setJson(Object j) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object getJson() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Options {

        final String action;

        final int batch;

        final boolean mapping;

        final boolean output;

        final int samples;

        final boolean serde;

        final String type;

        final boolean verbose;

        final String url;

        final String query;

        final String file;

        final boolean requiresJdbc;

        private Options(String url, String query, String file) {
            action = System.getProperty("action", "read").toLowerCase();
            batch = Integer.getInteger("batch", 1000);
            mapping = Boolean.getBoolean("mapping");
            output = Boolean.getBoolean("output");
            samples = Integer.getInteger("samples", 500000000);
            serde = !"false".equalsIgnoreCase(System.getProperty("serde", ""));
            type = System.getProperty("type", "").toLowerCase();
            verbose = Boolean.getBoolean("verbose");
            this.url = url;
            this.requiresJdbc = url.length() > 5 && "jdbc:".equalsIgnoreCase(url.substring(0, 5));
            if (query == null || query.isEmpty()) {
                this.query = isLoadAction() || isWriteAction() ? getInsertQuery() : getSelectQuery();
            } else {
                this.query = query;
            }
            if (file == null || file.isEmpty()) {
                if (output) {
                    this.file = requiresJdbc ? "jdbc.out" : "java.out";
                } else {
                    this.file = "";
                }
            } else {
                this.file = file;
            }
            if (verbose) {
                println("Arguments:");
                println("  -   url=%s", this.url);
                println("  - query=%s", this.query);
                println("  -  file=%s", this.file);
                println();
                println("Options:\n  - action=%s, batch=%d, mapping=%s,\n  - output=%s, samples=%d, serde=%s, type=%s", action, batch, mapping, output, samples, serde, type);
            }
        }

        int getSamples() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean hasFile() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean hasMapping() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isDumpAction() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isLoadAction() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isWriteAction() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isInt8() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isUInt64() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isDateTime() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isDecimal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isMixed() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isTuple() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isNested() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isJson() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        List<ClickHouseColumn> getColumns() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ClickHouseDeserializer getDerializer(ClickHouseConfig config) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ClickHouseSerializer getSerializer(ClickHouseConfig config) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ClickHouseSerializer[] getSerializers(ClickHouseConfig config) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        String getSelectQuery() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        String getInsertQuery() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class GenericQuery {

        static final ClickHouseFormat defaultFormat = ClickHouseFormat.RowBinaryWithNamesAndTypes;

        protected final Options options;

        protected GenericQuery(Options options) {
            this.options = options;
        }

        final long run() throws ClickHouseException, SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        long read(ResultSet rs) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        long read(ClickHouseResponse response) throws ClickHouseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        long write(Connection conn) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        long write(Mutation request) throws ClickHouseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final long dump() throws ClickHouseException, SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final long load(Options options) throws ClickHouseException, SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final long read(Options options) throws ClickHouseException, SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final long write(Options options) throws ClickHouseException, SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Int8Query extends GenericQuery {

        Int8Query(Options options) {
            super(options);
        }

        @Override
        long read(ResultSet rs) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        long read(ClickHouseResponse response) throws ClickHouseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        long write(Connection conn) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        long write(Mutation request) throws ClickHouseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class UInt64Query extends GenericQuery {

        UInt64Query(Options options) {
            super(options);
        }

        @Override
        long read(ResultSet rs) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        long read(ClickHouseResponse response) throws ClickHouseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        long write(Connection conn) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        long write(Mutation request) throws ClickHouseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class StringQuery extends GenericQuery {

        StringQuery(Options options) {
            super(options);
        }

        @Override
        long read(ResultSet rs) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        long read(ClickHouseResponse response) throws ClickHouseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        long write(Connection conn) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        long write(Mutation request) throws ClickHouseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class MixedQuery extends GenericQuery {

        MixedQuery(Options options) {
            super(options);
        }

        @Override
        long read(ResultSet rs) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        long read(ClickHouseResponse response) throws ClickHouseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        long write(Connection conn) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        long write(Mutation request) throws ClickHouseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static void println() {
        // NOSONAR
        System.out.println();
    }

    private static void println(Object msg, Object... args) {
        if (args == null || args.length == 0) {
            // NOSONAR
            System.out.println(msg);
        } else {
            // NOSONAR
            System.out.println(String.format(Locale.ROOT, Objects.toString(msg), args));
        }
    }

    private static void printUsage() {
        String execFile = "clickhouse-jdbc-bin";
        try {
            File file = Paths.get(Main.class.getProtectionDomain().getCodeSource().getLocation().toURI()).toFile();
            if (file.isFile()) {
                execFile = file.getName();
                if (!Files.isExecutable(file.toPath())) {
                    execFile = "java -jar " + execFile;
                }
            } else {
                execFile = "java -cp " + file.getCanonicalPath() + " " + Main.class.getName();
            }
        } catch (Exception e) {
            // ignore
        }
        final int index = execFile.indexOf(' ');
        println("Usage: %s <URL> [QUERY] [FILE]", index > 0 ? (execFile.substring(0, index) + " [PROPERTIES]" + execFile.substring(index)) : (execFile + " [PROPERTIES]"));
        println();
        println("Properties: -Dkey=value [-Dkey=value]*");
        println("  action \tAction, one of read(default), write, dump(no deserialization), and load(no serialization)");
        println("  batch  \tBatch size for JDBC writing, defaults to 1000");
        println("  mapping\tWhether to map record into POJO, defaults to false");
        println("  output \tWhether to write raw response into stdout or a file(java.out or jdbc.out), defaults to false");
        println("  samples\tSamples, defaults to 500000000");
        println("  serde  \tWhether to use default serialization/deserializion mechanism in Java client, defaults to true");
        println("  type   \tPredefined QUERY, one of Int8, UInt64, String, Array, Tuple, Nested, and Mixed");
        println("  verbose\tWhether to show logs, defaults to false");
        println();
        println("Examples:");
        println("  -  %s 'https://localhost?sslmode=none' 'select 1' -", index > 0 ? (execFile.substring(0, index) + " -Dverbose=true" + execFile.substring(index)) : (execFile + " -Dverbose=true"));
        println("  -  %s 'jdbc:ch://user:password@localhost:8123/default' 'select 1' output.file", execFile);
        println("  -  %s 'jdbc:ch:http://node1,node2,node3/default' 'insert into table1' input.file", execFile);
    }

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Main() {
    }
}
