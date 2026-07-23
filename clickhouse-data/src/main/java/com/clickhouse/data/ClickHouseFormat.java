package com.clickhouse.data;

import java.util.Locale;

/**
 * All formats supported by ClickHouse. More information at:
 * https://clickhouse.com/docs/en/interfaces/formats/.
 */
@SuppressWarnings("squid:S115")
public enum ClickHouseFormat {

    // start with the most common ones
    // https://clickhouse.com/docs/en/interfaces/formats/#rowbinary
    RowBinary(true, true, true, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#rowbinarywithnames
    RowBinaryWithNames(true, true, true, true, true, RowBinary),
    // https://clickhouse.com/docs/en/interfaces/formats/#rowbinarywithnamesandtypes
    RowBinaryWithNamesAndTypes(true, true, true, true, true, RowBinary),
    // https://clickhouse.com/docs/en/interfaces/formats#rowbinarywithdefaults
    RowBinaryWithDefaults(true, false, true, true, true, RowBinary),
    // https://clickhouse.com/docs/en/interfaces/formats/#tabseparated
    TabSeparated(true, true, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#tabseparatedraw
    TabSeparatedRaw(true, true, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#tabseparatedrawwithnames
    TabSeparatedRawWithNames(true, true, false, true, true, TabSeparatedRaw),
    // https://clickhouse.com/docs/en/interfaces/formats/#tabseparatedrawwithnamesandtypes
    TabSeparatedRawWithNamesAndTypes(true, true, false, true, true, TabSeparatedRaw),
    // https://clickhouse.com/docs/en/interfaces/formats/#tabseparatedwithnames
    TabSeparatedWithNames(true, true, false, true, true, TabSeparated),
    // https://clickhouse.com/docs/en/interfaces/formats/#tabseparatedwithnamesandtypes
    TabSeparatedWithNamesAndTypes(true, true, false, true, true, TabSeparated),
    // and the rest
    // https://clickhouse.com/docs/en/interfaces/formats/#arrow
    Arrow(true, true, true, true, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#arrowstream
    ArrowStream(true, true, true, true, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#avro
    Avro(true, true, true, true, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#avroconfluent
    AvroConfluent(true, false, true, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#csv
    CSV(true, true, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#csvwithnames
    CSVWithNames(true, true, false, true, true, CSV),
    // https://clickhouse.com/docs/en/interfaces/formats/#csvwithnamesandtypes
    CSVWithNamesAndTypes(true, true, false, true, true, CSV),
    // https://clickhouse.com/docs/en/interfaces/formats/#capnproto
    CapnProto(true, false, true, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#format-customseparated
    CustomSeparated(true, true, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#customseparatedwithnames
    CustomSeparatedWithNames(true, true, false, true, true, CustomSeparated),
    // https://clickhouse.com/docs/en/interfaces/formats/#customseparatedwithnamesandtypes
    CustomSeparatedWithNamesAndTypes(true, true, false, true, true, CustomSeparated),
    CustomSeparatedIgnoreSpaces(true, false, false, false, true),
    CustomSeparatedIgnoreSpacesWithNames(true, false, false, true, true, CustomSeparatedIgnoreSpaces),
    CustomSeparatedIgnoreSpacesWithNamesAndTypes(true, false, false, true, true, CustomSeparatedIgnoreSpaces),
    HiveText(true, false, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoncompacteachrow
    JSONCompactEachRow(true, true, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoncompacteachrowwithnames
    JSONCompactEachRowWithNames(true, true, false, true, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoncompacteachrowwithnamesandtypes
    JSONCompactEachRowWithNamesAndTypes(true, true, false, true, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#json
    JSON(false, true, false, false, false, JSONCompactEachRow),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsonasobject
    JSONAsObject(true, false, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsonasstring
    JSONAsString(true, false, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoncolumns
    JSONColumns(true, true, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoncolumnsmonoblock
    JSONColumnsWithMetadata(true, true, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoncompact
    JSONCompact(false, true, false, false, false, JSONCompactEachRow),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoncompactcolumns
    JSONCompactColumns(true, true, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoncompactstringeachrow
    JSONCompactStringsEachRow(true, true, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoncompactstringeachrowwithnames
    JSONCompactStringsEachRowWithNames(true, true, false, true, true, JSONCompactStringsEachRow),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoncompactstringeachrowwithnamesandtypes
    JSONCompactStringsEachRowWithNamesAndTypes(true, true, false, true, true, JSONCompactStringsEachRow),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoncompactstrings
    JSONCompactStrings(false, true, false, false, false, JSONCompactStringsEachRow),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoneachrow
    JSONEachRow(true, true, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/PrettyJSONEachRow
    PrettyJSONEachRow(false, true, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoneachrowwithprogress
    JSONEachRowWithProgress(false, true, false, false, true, JSONEachRow),
    // alias of JSONEachRow
    JSONLines(true, true, false, false, true),
    // alias of JSONEachRow
    NDJSON(true, true, true, true, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsonobjecteachrow
    JSONObjectEachRow(true, false, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsonstringseachrow
    JSONStringsEachRow(true, true, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsonstringseachrowwithprogress
    JSONStringsEachRowWithProgress(false, true, false, false, true, JSONStringsEachRow),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsoneachrow
    JSONStringEachRow(false, false, false, false, true, JSONStringsEachRow),
    // https://clickhouse.com/docs/en/interfaces/formats/#jsonstring
    JSONStrings(false, true, false, false, false, JSONStringsEachRow),
    // https://clickhouse.com/docs/en/interfaces/formats/#lineasstring
    LineAsString(true, false, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#lineasstringwithnames
    LineAsStringWithNames(false, true, false, false, true, LineAsString),
    // https://clickhouse.com/docs/en/interfaces/formats/#lineasstringwithnamesandtypes
    LineAsStringWithNamesAndTypes(false, true, false, false, true, LineAsString),
    // https://clickhouse.com/docs/en/interfaces/formats/#lineasstring
    Markdown(false, true, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#msgpack
    MsgPack(true, true, true, false, false),
    MySQLDump(true, false, false, false, true),
    MySQLWire(false, true, true, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#native
    Native(true, true, true, true, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#null
    Null(false, true, false, false, false),
    ODBCDriver2(false, true, true, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#orc
    ORC(true, true, true, true, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#parquet
    Parquet(true, true, true, true, false),
    PostgreSQLWire(false, true, true, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#pretty
    Pretty(false, true, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#prettycompact
    PrettyCompact(false, true, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#prettycompactmonoblock
    PrettyCompactMonoBlock(false, true, false, false, false),
    PrettyCompactNoEscapes(false, true, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#prettymonoblock
    PrettyMonoBlock(false, true, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#prettynoescapes
    PrettyNoEscapes(false, true, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#prettynoescapes
    PrettyNoEscapesMonoBlock(false, true, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#prettyspace
    PrettySpace(false, true, false, false, false),
    PrettySpaceMonoBlock(false, true, false, false, false),
    PrettySpaceNoEscapes(false, true, false, false, false),
    PrettySpaceNoEscapesMonoBlock(false, true, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#prometheus
    Prometheus(false, true, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#protobuf
    Protobuf(true, true, true, true, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#protobuflist
    ProtobufList(true, true, true, true, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#protobufsingle
    ProtobufSingle(true, true, true, true, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#rawblob
    RawBLOB(true, true, true, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#regexp
    Regexp(true, false, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#sqlinsert
    SQLInsert(false, true, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#tskv
    TSKV(true, true, false, false, false),
    // alias of TabSeparated
    TSV(true, true, false, false, true),
    // alias of TabSeparatedRaw
    TSVRaw(true, true, false, false, true),
    // alias of TabSeparatedRawWithNames
    TSVRawWithNames(true, true, false, true, true, TSV),
    // alias of TabSeparatedRawWithNamesAndTypes
    TSVRawWithNamesAndTypes(true, true, false, true, true, TSV),
    // alias of TabSeparatedWithNames
    TSVWithNames(true, true, false, true, true, TSV),
    // alias of TabSeparatedWithNamesAndTypes
    TSVWithNamesAndTypes(true, true, false, true, true, TSV),
    // https://clickhouse.com/docs/en/interfaces/formats/#template
    Template(true, true, false, true, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#templateignorespaces
    TemplateIgnoreSpaces(true, false, false, true, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#values
    Values(true, true, false, false, true),
    // https://clickhouse.com/docs/en/interfaces/formats/#vertical
    Vertical(false, true, false, false, false),
    // https://clickhouse.com/docs/en/interfaces/formats/#xml
    XML(false, true, false, false, false);

    public static ClickHouseFormat fromFileName(String file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final boolean input;

    private final boolean output;

    private final boolean binary;

    private final boolean header;

    private final boolean rowBased;

    private final ClickHouseFormat defaultInput;

    /**
     * Simplified constructor. Same as
     * {@code new ClickHouseFormat(input, output, binary, header, rowBased, null)}.
     *
     * @param input    whether the format can be used for input
     * @param output   whether the format can be used for output
     * @param binary   whether the format is binary-based
     * @param header   whether the format contains header like names and/or
     *                 types
     * @param rowBased whether the format is row-based
     */
    ClickHouseFormat(boolean input, boolean output, boolean binary, boolean header, boolean rowBased) {
        this(input, output, binary, header, rowBased, null);
    }

    /**
     * Default constructor.
     *
     * @param input              whether the format can be used for input
     * @param output             whether the format can be used for output
     * @param binary             whether the format is binary-based
     * @param header             whether the format contains header like names
     *                           and/or types
     * @param rowBased           whether the format is row-based
     * @param defaultInputFormat default format can be used for input, null means
     *                           one of the current format, RowBinary or
     *                           TabSeparated
     */
    ClickHouseFormat(boolean input, boolean output, boolean binary, boolean header, boolean rowBased, ClickHouseFormat defaultInputFormat) {
        this.input = input;
        this.output = output;
        this.binary = binary;
        this.header = output && header;
        this.rowBased = rowBased;
        if (defaultInputFormat != null) {
            defaultInput = defaultInputFormat;
        } else if (input) {
            defaultInput = this;
        } else {
            String typeName = binary ? "RowBinary" : "TabSeparated";
            try {
                defaultInput = (ClickHouseFormat) getClass().getField(typeName).get(null);
            } catch (Exception e) {
                throw new IllegalArgumentException("Failed to initialize format", e);
            }
        }
    }

    public boolean supportsInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean supportsOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBinary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRowBased() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseFormat defaultInputFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
