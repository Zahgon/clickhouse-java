package com.clickhouse.data;

import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * This defines a data processor for dealing with serialization and
 * deserialization of one or multiple {@link ClickHouseFormat}. Unlike
 * {@link ClickHouseDeserializer} and {@link ClickHouseSerializer}, which is for
 * specific column or data type, data processor is a combination of both, and it
 * can handle more scenarios like separator between columns and rows.
 */
@Deprecated
public abstract class ClickHouseDataProcessor {

    protected static final class DefaultSerDe {

        public final ClickHouseColumn[] columns;

        public final ClickHouseValue[] templates;

        public final ClickHouseDeserializer[] deserializers;

        public final ClickHouseSerializer[] serializers;

        private final List<ClickHouseColumn> columnList;

        private final Map<String, Serializable> settings;

        private final ClickHouseRecord currentRecord;

        private final Iterator<ClickHouseRecord> records;

        private final Iterator<ClickHouseValue> values;

        private final Map<String, Integer> columnsIndex;

        DefaultSerDe(ClickHouseDataProcessor processor) throws IOException {
            if (processor.initialSettings == null || processor.initialSettings.isEmpty()) {
                this.settings = Collections.emptyMap();
            } else {
                this.settings = Collections.unmodifiableMap(new HashMap<>(processor.initialSettings));
            }
            List<ClickHouseColumn> list = processor.initialColumns;
            if (list == null && processor.input != null) {
                list = processor.readColumns();
            }
            int colCount = 0;
            if (list == null || list.isEmpty()) {
                this.columns = ClickHouseColumn.EMPTY_ARRAY;
                this.templates = ClickHouseValues.EMPTY_VALUES;
            } else {
                colCount = list.size();
                int idx = 0;
                this.columns = new ClickHouseColumn[colCount];
                this.templates = new ClickHouseValue[colCount];
                for (ClickHouseColumn column : list) {
                    column.setColumnIndex(idx, colCount);
                    this.columns[idx] = column;
                    this.templates[idx] = column.newValue(processor.config);
                    idx++;
                }
            }
            this.columnList = Collections.unmodifiableList(Arrays.asList(this.columns));
            this.columnsIndex = IntStream.range(0, columnList.size()).boxed().collect(Collectors.toMap(i -> columnList.get(i).getColumnName(), i -> i));
            if (processor.input == null) {
                this.currentRecord = ClickHouseRecord.EMPTY;
                this.records = Collections.emptyIterator();
                this.values = Collections.emptyIterator();
                this.deserializers = new ClickHouseDeserializer[0];
                this.serializers = new ClickHouseSerializer[colCount];
                for (int i = 0; i < colCount; i++) {
                    this.serializers[i] = processor.getSerializer(processor.config, this.columns[i]);
                }
            } else {
                this.currentRecord = new ClickHouseSimpleRecord(this.columnsIndex, this.templates);
                this.records = ClickHouseChecker.nonNull(processor.initRecords(), "Records");
                this.values = ClickHouseChecker.nonNull(processor.initValues(), "Values");
                this.deserializers = new ClickHouseDeserializer[colCount];
                this.serializers = new ClickHouseSerializer[0];
                for (int i = 0; i < colCount; i++) {
                    this.deserializers[i] = processor.getDeserializer(processor.config, this.columns[i]);
                }
            }
        }

        public Serializable getSetting(String setting) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static final class UseObjectConfig extends ClickHouseDataConfig.Wrapped {

        public UseObjectConfig(ClickHouseDataConfig config) {
            super(config);
        }

        @Override
        public boolean isUseObjectsInArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RecordsIterator implements Iterator<ClickHouseRecord> {

        private final ClickHouseDataProcessor processor;

        RecordsIterator(ClickHouseDataProcessor processor) {
            this.processor = processor;
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseRecord next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ValuesIterator implements Iterator<ClickHouseValue> {

        private final ClickHouseDataProcessor processor;

        ValuesIterator(ClickHouseDataProcessor processor) {
            this.processor = processor;
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseValue next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static final List<ClickHouseColumn> DEFAULT_COLUMNS = Collections.singletonList(ClickHouseColumn.of("results", "Nullable(String)"));

    protected static final String ERROR_FAILED_TO_READ = "Failed to read column #%d of %d: %s";

    protected static final String ERROR_FAILED_TO_WRITE = "Failed to write column #%d of %d: %s";

    protected static final String ERROR_REACHED_END_OF_STREAM = "Reached end of the stream when reading column #%d of %d: %s";

    protected static final String ERROR_UNKNOWN_DATA_TYPE = "Unsupported data type: ";

    protected final ClickHouseDataConfig config;

    protected final ClickHouseInputStream input;

    protected final ClickHouseOutputStream output;

    protected final Map<String, Serializable> extraProps;

    protected DefaultSerDe serde;

    /**
     * Column index shared by {@link #read(ClickHouseValue)}, {@link #records()},
     * and {@link #values()}.
     */
    protected int readPosition;

    /**
     * Column index shared by {@link #write(ClickHouseValue)}.
     */
    protected int writePosition;

    private final List<ClickHouseColumn> initialColumns;

    private final Map<String, Serializable> initialSettings;

    protected boolean hasMoreToRead() throws UncheckedIOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method calls {@link #readAndFill(ClickHouseRecord)} and resets
     * {@code readPosition} to zero(first column).
     *
     * @return non-null record
     * @throws NoSuchElementException when no more record to read
     * @throws UncheckedIOException   when failed to read data from input stream
     */
    private ClickHouseRecord nextRecord() throws NoSuchElementException, UncheckedIOException {
        final DefaultSerDe s = getInitializedSerDe();
        final ClickHouseRecord r = config.isReuseValueWrapper() ? s.currentRecord : s.currentRecord.copy();
        try {
            readAndFill(r);
        } catch (StreamCorruptedException e) {
            byte[] search = "ode: ".getBytes(StandardCharsets.US_ASCII);
            byte[] bytes = input.getBuffer().array();
            int index = ClickHouseByteUtils.indexOf(bytes, search);
            if (index > 0 && bytes[--index] == (byte) 'C') {
                throw new UncheckedIOException(new String(bytes, index, bytes.length - index, StandardCharsets.UTF_8), e);
            } else {
                throw new UncheckedIOException(ClickHouseUtils.format(ERROR_FAILED_TO_READ, readPosition + 1, s.columns.length, s.columns[readPosition]), e);
            }
        } catch (EOFException e) {
            if (readPosition == 0) {
                // end of the stream, which is fine
                throw new NoSuchElementException("No more record");
            } else {
                throw new UncheckedIOException(ClickHouseUtils.format(ERROR_REACHED_END_OF_STREAM, readPosition + 1, s.columns.length, s.columns[readPosition]), e);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(ClickHouseUtils.format(ERROR_FAILED_TO_READ, readPosition + 1, s.columns.length, s.columns[readPosition]), e);
        }
        return r;
    }

    /**
     * This method calls {@link #readAndFill(ClickHouseValue, ClickHouseColumn)} and
     * updates {@code readPosition} to point to next column.
     *
     * @return non-null value
     * @throws NoSuchElementException when no more value to read
     * @throws UncheckedIOException   when failed to read data from input stream
     */
    private ClickHouseValue nextValue() throws NoSuchElementException, UncheckedIOException {
        final DefaultSerDe s = getInitializedSerDe();
        final ClickHouseValue value = config.isReuseValueWrapper() ? s.templates[readPosition] : s.templates[readPosition].copy();
        try {
            readAndFill(value);
        } catch (EOFException e) {
            if (readPosition == 0) {
                // end of the stream, which is fine
                throw new NoSuchElementException("No more value");
            } else {
                throw new UncheckedIOException(ClickHouseUtils.format(ERROR_REACHED_END_OF_STREAM, readPosition + 1, s.columns.length, s.columns[readPosition]), e);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(ClickHouseUtils.format(ERROR_FAILED_TO_READ, readPosition + 1, s.columns.length, s.columns[readPosition]), e);
        }
        return value;
    }

    protected ClickHouseDeserializer[] buildDeserializeSteps(ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseSerializer[] buildSerializeSteps(ClickHouseColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final DefaultSerDe getInitializedSerDe() throws UncheckedIOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Iterator<ClickHouseRecord> initRecords() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Iterator<ClickHouseValue> initValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void readAndFill(ClickHouseRecord r) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void readAndFill(ClickHouseValue value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads columns from input stream. Usually this will be only called once during
     * instantiation.
     *
     * @return non-null list of columns
     * @throws IOException when failed to read columns from input stream
     */
    protected abstract List<ClickHouseColumn> readColumns() throws IOException;

    /**
     * Default constructor.
     *
     * @param config   non-null confinguration contains information like format
     * @param input    input stream for deserialization, can be null when
     *                 {@code output} is available
     * @param output   outut stream for serialization, can be null when
     *                 {@code input} is available
     * @param columns  nullable columns
     * @param settings nullable settings
     * @throws IOException when failed to read columns from input stream
     */
    protected ClickHouseDataProcessor(ClickHouseDataConfig config, ClickHouseInputStream input, ClickHouseOutputStream output, List<ClickHouseColumn> columns, Map<String, Serializable> settings) throws IOException {
        this.config = ClickHouseChecker.nonNull(config, ClickHouseDataConfig.TYPE_NAME);
        if (input == null && output == null) {
            throw new IllegalArgumentException("One of input and output stream must not be null");
        }
        this.input = input;
        this.output = output;
        this.extraProps = new HashMap<>();
        this.initialColumns = columns;
        this.initialSettings = settings;
        this.serde = null;
        // this.writer = this.columns.length == 0 || output == null ? null :
        // initWriter();
        this.readPosition = 0;
        this.writePosition = 0;
    }

    public boolean hasExtraProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Serializable> T getExtraProperty(String key, Class<T> valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract ClickHouseDeserializer getDeserializer(ClickHouseDataConfig config, ClickHouseColumn column);

    public final ClickHouseDeserializer[] getDeserializers(ClickHouseDataConfig config, List<ClickHouseColumn> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract ClickHouseSerializer getSerializer(ClickHouseDataConfig config, ClickHouseColumn column);

    public final ClickHouseSerializer[] getSerializers(ClickHouseDataConfig config, List<ClickHouseColumn> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final List<ClickHouseColumn> getColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ClickHouseInputStream getInputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ClickHouseOutputStream getOutputStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Iterable<ClickHouseRecord> records() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <T> Iterable<T> records(Class<T> objClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T> Iterable<T> records(Class<T> objClass, T template) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Iterable<ClickHouseValue> values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseValue read(ClickHouseValue value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void write(ClickHouseValue value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
