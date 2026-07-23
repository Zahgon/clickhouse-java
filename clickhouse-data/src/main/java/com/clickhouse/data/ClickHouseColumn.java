package com.clickhouse.data;

import com.clickhouse.data.value.ClickHouseArrayValue;
import com.clickhouse.data.value.ClickHouseBigDecimalValue;
import com.clickhouse.data.value.ClickHouseBigIntegerValue;
import com.clickhouse.data.value.ClickHouseBitmapValue;
import com.clickhouse.data.value.ClickHouseBoolValue;
import com.clickhouse.data.value.ClickHouseByteValue;
import com.clickhouse.data.value.ClickHouseDateTimeValue;
import com.clickhouse.data.value.ClickHouseDateValue;
import com.clickhouse.data.value.ClickHouseDoubleValue;
import com.clickhouse.data.value.ClickHouseEmptyValue;
import com.clickhouse.data.value.ClickHouseEnumValue;
import com.clickhouse.data.value.ClickHouseFloatValue;
import com.clickhouse.data.value.ClickHouseGeoMultiPolygonValue;
import com.clickhouse.data.value.ClickHouseGeoPointValue;
import com.clickhouse.data.value.ClickHouseGeoPolygonValue;
import com.clickhouse.data.value.ClickHouseGeoRingValue;
import com.clickhouse.data.value.ClickHouseIntegerValue;
import com.clickhouse.data.value.ClickHouseIpv4Value;
import com.clickhouse.data.value.ClickHouseIpv6Value;
import com.clickhouse.data.value.ClickHouseLongValue;
import com.clickhouse.data.value.ClickHouseMapValue;
import com.clickhouse.data.value.ClickHouseNestedValue;
import com.clickhouse.data.value.ClickHouseOffsetDateTimeValue;
import com.clickhouse.data.value.ClickHouseShortValue;
import com.clickhouse.data.value.ClickHouseStringValue;
import com.clickhouse.data.value.ClickHouseTupleValue;
import com.clickhouse.data.value.ClickHouseUuidValue;
import com.clickhouse.data.value.array.ClickHouseBoolArrayValue;
import com.clickhouse.data.value.array.ClickHouseByteArrayValue;
import com.clickhouse.data.value.array.ClickHouseDoubleArrayValue;
import com.clickhouse.data.value.array.ClickHouseFloatArrayValue;
import com.clickhouse.data.value.array.ClickHouseIntArrayValue;
import com.clickhouse.data.value.array.ClickHouseLongArrayValue;
import com.clickhouse.data.value.array.ClickHouseShortArrayValue;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.stream.Collectors;

/**
 * This class represents a column defined in database.
 */
public final class ClickHouseColumn implements Serializable {

    public static final String TYPE_NAME = "Column";

    public static final ClickHouseColumn[] EMPTY_ARRAY = new ClickHouseColumn[0];

    private static final long serialVersionUID = 8228660689532259640L;

    private static final String ERROR_MISSING_NESTED_TYPE = "Missing nested data type";

    private static final String KEYWORD_NULLABLE = "Nullable";

    private static final String KEYWORD_LOW_CARDINALITY = "LowCardinality";

    private static final String KEYWORD_AGGREGATE_FUNCTION = ClickHouseDataType.AggregateFunction.name();

    private static final String KEYWORD_SIMPLE_AGGREGATE_FUNCTION = ClickHouseDataType.SimpleAggregateFunction.name();

    private static final String KEYWORD_ARRAY = ClickHouseDataType.Array.name();

    private static final String KEYWORD_TUPLE = ClickHouseDataType.Tuple.name();

    private static final String KEYWORD_OBJECT = ClickHouseDataType.Object.name();

    private static final String KEYWORD_MAP = ClickHouseDataType.Map.name();

    private static final String KEYWORD_NESTED = ClickHouseDataType.Nested.name();

    private static final String KEYWORD_VARIANT = ClickHouseDataType.Variant.name();

    private static final String KEYWORD_JSON = ClickHouseDataType.JSON.name();

    private int columnCount;

    private int columnIndex;

    private String columnName;

    private String originalTypeName;

    private ClickHouseAggregateFunction aggFuncType;

    private ClickHouseDataType dataType;

    // in case of Simple Aggregate function it is first argument datatype
    private ClickHouseDataType valueDataType;

    private boolean nullable;

    private boolean hasDefault;

    private boolean lowCardinality;

    private boolean lowCardinalityDisabled;

    private TimeZone timeZone;

    private int precision;

    private int scale;

    private List<ClickHouseColumn> nested;

    private List<String> parameters;

    private ClickHouseEnum enumConstants;

    private Map<String, ClickHouseColumn> jsonPredefinedPaths;

    private int arrayLevel;

    private ClickHouseColumn arrayBaseColumn;

    private boolean fixedByteLength;

    private int estimatedByteLength;

    private ClickHouseValue template;

    private Map<Class<?>, Integer> classToVariantOrdNumMap;

    private Map<Class<?>, Integer> arrayToVariantOrdNumMap;

    private Map<Class<?>, Integer> mapKeyToVariantOrdNumMap;

    private Map<Class<?>, Integer> mapValueToVariantOrdNumMap;

    public enum DefaultValue {

        DEFAULT("Default"), MATERIALIZED("MATERIALIZED"), EPHEMERAL("EPHEMERAL"), ALIAS("ALIAS");

        public final String defaultValue;

        DefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
        }
    }

    private DefaultValue defaultValue;

    private String defaultExpression;

    private static ClickHouseColumn update(ClickHouseColumn column) {
        column.enumConstants = ClickHouseEnum.EMPTY;
        int size = column.parameters.size();
        column.precision = column.dataType.getMaxPrecision();
        switch(column.dataType) {
            case Array:
                if (!column.nested.isEmpty()) {
                    column.arrayLevel = 1;
                    column.arrayBaseColumn = column.nested.get(0);
                    while (column.arrayLevel < 255) {
                        if (column.arrayBaseColumn.dataType == ClickHouseDataType.Array) {
                            column.arrayLevel++;
                            column.arrayBaseColumn = column.arrayBaseColumn.nested.get(0);
                        } else {
                            break;
                        }
                    }
                }
                break;
            case Bool:
                column.template = ClickHouseBoolValue.ofNull();
                break;
            case Enum:
            case Enum8:
            case Enum16:
                column.template = ClickHouseEnumValue.ofNull(column.enumConstants = new ClickHouseEnum(column.parameters));
                break;
            case Int8:
                column.template = ClickHouseByteValue.ofNull();
                break;
            case Int16:
                column.template = ClickHouseShortValue.ofNull();
                break;
            case Int32:
                column.template = ClickHouseIntegerValue.ofNull();
                break;
            case IntervalYear:
            case IntervalQuarter:
            case IntervalMonth:
            case IntervalWeek:
            case IntervalDay:
            case IntervalHour:
            case IntervalMinute:
            case IntervalSecond:
            case IntervalMicrosecond:
            case IntervalMillisecond:
            case IntervalNanosecond:
            case Int64:
                column.template = ClickHouseLongValue.ofNull(false);
                break;
            case UInt64:
                column.template = ClickHouseLongValue.ofUnsignedNull();
                break;
            case Int128:
            case UInt128:
            case Int256:
            case UInt256:
                column.template = ClickHouseBigIntegerValue.ofNull();
                break;
            case Float32:
                column.template = ClickHouseFloatValue.ofNull();
                break;
            case Float64:
                column.template = ClickHouseDoubleValue.ofNull();
                break;
            case Date:
            case Date32:
                column.template = ClickHouseDateValue.ofNull();
                break;
            case DateTime:
                if (size >= 2) {
                    // same as DateTime64
                    if (!column.nullable) {
                        column.estimatedByteLength += ClickHouseDataType.DateTime64.getByteLength();
                    }
                    column.template = ClickHouseOffsetDateTimeValue.ofNull(column.scale = Integer.parseInt(column.parameters.get(0)), column.timeZone = TimeZone.getTimeZone(column.parameters.get(1).replace("'", "")));
                } else if (size == 1) {
                    // same as DateTime32
                    if (!column.nullable) {
                        column.estimatedByteLength += ClickHouseDataType.DateTime32.getByteLength();
                    }
                    column.template = ClickHouseOffsetDateTimeValue.ofNull(column.scale, // unfortunately this will fall back to GMT if the time zone cannot be resolved
                    column.timeZone = TimeZone.getTimeZone(column.parameters.get(0).replace("'", "")));
                }
                break;
            case DateTime32:
            case Time:
                if (size > 0) {
                    column.template = ClickHouseOffsetDateTimeValue.ofNull(column.scale, // unfortunately this will fall back to GMT if the time zone cannot be resolved
                    column.timeZone = TimeZone.getTimeZone(column.parameters.get(0).replace("'", "")));
                }
                break;
            case DateTime64:
            case Time64:
                if (size > 0) {
                    column.scale = Integer.parseInt(column.parameters.get(0));
                }
                if (size > 1) {
                    column.template = ClickHouseOffsetDateTimeValue.ofNull(column.scale, column.timeZone = TimeZone.getTimeZone(column.parameters.get(1).replace("'", "")));
                }
                break;
            case Decimal:
                if (size >= 2) {
                    column.precision = Integer.parseInt(column.parameters.get(0));
                    column.scale = Integer.parseInt(column.parameters.get(1));
                    if (!column.nullable) {
                        if (column.precision > ClickHouseDataType.Decimal128.getMaxScale()) {
                            column.estimatedByteLength += ClickHouseDataType.Decimal256.getByteLength();
                        } else if (column.precision > ClickHouseDataType.Decimal64.getMaxScale()) {
                            column.estimatedByteLength += ClickHouseDataType.Decimal128.getByteLength();
                        } else if (column.precision > ClickHouseDataType.Decimal32.getMaxScale()) {
                            column.estimatedByteLength += ClickHouseDataType.Decimal64.getByteLength();
                        } else {
                            column.estimatedByteLength += ClickHouseDataType.Decimal32.getByteLength();
                        }
                    }
                }
                column.template = ClickHouseBigDecimalValue.ofNull();
                break;
            case Decimal32:
            case Decimal64:
            case Decimal128:
            case Decimal256:
                if (size > 0) {
                    column.scale = Integer.parseInt(column.parameters.get(0));
                }
                column.template = ClickHouseBigDecimalValue.ofNull();
                break;
            case IPv4:
                column.template = ClickHouseIpv4Value.ofNull();
                break;
            case IPv6:
                column.template = ClickHouseIpv6Value.ofNull();
                break;
            case FixedString:
                if (size > 0) {
                    column.precision = Integer.parseInt(column.parameters.get(0));
                    if (!column.nullable) {
                        column.estimatedByteLength += column.precision;
                    }
                }
                column.template = ClickHouseStringValue.ofNull();
                break;
            case Object:
            case JSON:
            case String:
                column.fixedByteLength = false;
                if (!column.nullable) {
                    column.estimatedByteLength += 1;
                }
                column.template = ClickHouseStringValue.ofNull();
                break;
            case UUID:
                column.template = ClickHouseUuidValue.ofNull();
                break;
            case Point:
                column.template = ClickHouseGeoPointValue.ofOrigin();
                break;
            case Ring:
                column.template = ClickHouseGeoRingValue.ofEmpty();
                break;
            case Polygon:
                column.template = ClickHouseGeoPolygonValue.ofEmpty();
                break;
            case MultiPolygon:
                column.template = ClickHouseGeoMultiPolygonValue.ofEmpty();
                break;
            case Nested:
                column.template = ClickHouseNestedValue.ofEmpty(column.nested);
                break;
            case Tuple:
                column.template = ClickHouseTupleValue.of();
                break;
            case Nothing:
                column.template = ClickHouseEmptyValue.INSTANCE;
                break;
            case Variant:
                column.template = ClickHouseTupleValue.of();
                break;
            default:
                break;
        }
        return column;
    }

    protected static int readColumn(String args, int startIndex, int len, String name, List<ClickHouseColumn> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseColumn of(String columnName, ClickHouseDataType dataType, boolean nullable, int precision, int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseColumn of(String columnName, ClickHouseDataType dataType, boolean nullable, boolean lowCardinality, String... parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseColumn of(String columnName, ClickHouseDataType dataType, boolean nullable, ClickHouseColumn... nestedColumns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseColumn of(String columnName, String columnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseColumn of(ClickHouseDataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseColumn of(ClickHouseDataType dataType, boolean nullable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseColumn nullable(ClickHouseDataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseColumn string(boolean nullable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseColumn string() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseColumn array(String columnName, boolean nullable, ClickHouseColumn innerColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseColumn map(String columnName, boolean nullable, ClickHouseDataType keyColumn, ClickHouseColumn valueColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseColumn tuple(String columnName, boolean nullable, ClickHouseColumn... innerColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<ClickHouseColumn> parse(String args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final String JSON_MAX_PATHS_PARAM = "max_dynamic_paths";

    public static final String JSON_MAX_DYN_TYPES_PARAM = "max_dynamic_types";

    public static final String JSON_SKIP_MARKER = "SKIP";

    public static void parseJSONColumn(String args, List<ClickHouseColumn> nestedColumns, List<String> parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseColumn(ClickHouseDataType dataType, String columnName, String originalTypeName, boolean nullable, boolean lowCardinality, List<String> parameters, List<ClickHouseColumn> nestedColumns) {
        this(dataType, columnName, originalTypeName, nullable, lowCardinality, parameters, nestedColumns, ClickHouseEnum.EMPTY);
    }

    public ClickHouseColumn(ClickHouseDataType dataType, String columnName, String originalTypeName, boolean nullable, boolean lowCardinality, List<String> parameters, List<ClickHouseColumn> nestedColumns, ClickHouseEnum enumConstants) {
        this.aggFuncType = null;
        this.dataType = ClickHouseChecker.nonNull(dataType, "dataType");
        this.valueDataType = this.dataType;
        this.columnCount = 1;
        this.columnIndex = 0;
        this.columnName = columnName == null ? "" : columnName;
        this.originalTypeName = originalTypeName == null ? dataType.name() : originalTypeName;
        this.nullable = nullable;
        this.lowCardinality = lowCardinality;
        this.hasDefault = false;
        if (parameters == null || parameters.isEmpty()) {
            this.parameters = Collections.emptyList();
        } else {
            List<String> list = new ArrayList<>(parameters.size());
            list.addAll(parameters);
            this.parameters = Collections.unmodifiableList(list);
        }
        if (nestedColumns == null || nestedColumns.isEmpty()) {
            this.nested = Collections.emptyList();
        } else {
            List<ClickHouseColumn> list = new ArrayList<>(nestedColumns.size());
            list.addAll(nestedColumns);
            this.nested = Collections.unmodifiableList(list);
        }
        this.fixedByteLength = false;
        this.estimatedByteLength = 0;
        this.enumConstants = enumConstants;
    }

    protected void setColumnIndex(int index, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAggregateFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getVariantOrdNum(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFixedLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNested() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTuple() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNestedType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getArrayNestedLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseColumn getArrayBaseColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseDataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getObjectClass(ClickHouseDataConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getObjectClassForArray(ClickHouseDataConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getPrimitiveClass(ClickHouseDataConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseEnum getEnumConstants() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEstimatedLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getColumnCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getColumnIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getColumnName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOriginalTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFirstColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLastColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNullable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHasDefault(boolean hasDefault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultValue(DefaultValue defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DefaultValue getDefaultValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultExpression(String defaultExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDefaultExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLowCardinality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLowCardinalityDisabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void disableLowCardinality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeZone getTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeZone getTimeZoneOrDefault(TimeZone defaultTz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getScale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasNestedColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ClickHouseColumn> getNestedColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseColumn getKeyInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseColumn getValueInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseAggregateFunction getAggregateFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, ClickHouseColumn> getJsonPredefinedPaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseArraySequence newArrayValue(ClickHouseDataConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseValue newValue(ClickHouseDataConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClickHouseDataType getValueDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
