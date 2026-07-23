package com.clickhouse.benchmark.data;

import com.clickhouse.client.api.metadata.TableSchema;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataProcessor;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class SimpleDataSet implements DataSet {

    private static final DateTimeFormatter DATETIME_FORMATTER = new DateTimeFormatterBuilder().appendPattern("yyyy-MM-dd HH:mm:ss").toFormatter();

    private static final Logger LOGGER = LoggerFactory.getLogger(SimpleDataSet.class);

    private final String name = "simple";

    private final String tableName;

    private final int size;

    private final List<Map<String, Object>> data;

    private final List<byte[]> jsonBytes;

    public SimpleDataSet() {
        tableName = name + "_dataset_" + UUID.randomUUID().toString().replaceAll("-", "");
        size = 100000;
        data = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            Map<String, Object> row = new HashMap<>(20);
            row.put("trip_id", i);
            row.put("pickup_datetime", ZonedDateTime.now().format(DATETIME_FORMATTER));
            row.put("dropoff_datetime", ZonedDateTime.now().format(DATETIME_FORMATTER));
            row.put("pickup_longitude", ThreadLocalRandom.current().nextDouble(-180, 180));
            row.put("pickup_latitude", ThreadLocalRandom.current().nextDouble(-90, 90));
            row.put("dropoff_longitude", ThreadLocalRandom.current().nextDouble(-180, 180));
            row.put("dropoff_latitude", ThreadLocalRandom.current().nextDouble(-90, 90));
            row.put("passenger_count", ThreadLocalRandom.current().nextInt(1, 5));
            row.put("trip_distance", ThreadLocalRandom.current().nextDouble(0, 100));
            row.put("fare_amount", ThreadLocalRandom.current().nextDouble(0, 100));
            row.put("extra", ThreadLocalRandom.current().nextDouble(0, 100));
            row.put("tip_amount", ThreadLocalRandom.current().nextDouble(0, 100));
            row.put("tolls_amount", ThreadLocalRandom.current().nextDouble(0, 100));
            row.put("total_amount", ThreadLocalRandom.current().nextDouble(0, 100));
            row.put("payment_type", "CSH");
            row.put("pickup_ntaname", "NTA1");
            row.put("dropoff_ntaname", "NTA2");
            data.add(row);
        }
        jsonBytes = DataSets.convert(data, ClickHouseFormat.JSONEachRow);
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCreateTableString(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseFormat getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TableSchema getSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ClickHouseFormat> supportedFormats() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<byte[]> getBytesList(ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Map<String, Object>> getRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<ClickHouseRecord> clickHouseRecords;

    @Override
    public List<ClickHouseRecord> getClickHouseRecords() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Map<String, Object>> getRowsLimit(int numRows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<List<Object>> getRowsOrdered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ClickHouseRecord> getClickHouseRecordsLimit(int numRows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setClickHouseRecords(List<ClickHouseRecord> records) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ClickHouseDataProcessor dataProcessor;

    @Override
    public ClickHouseDataProcessor getClickHouseDataProcessor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setClickHouseDataProcessor(ClickHouseDataProcessor dataProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
