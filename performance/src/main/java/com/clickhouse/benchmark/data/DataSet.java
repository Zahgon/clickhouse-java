package com.clickhouse.benchmark.data;

import com.clickhouse.client.api.metadata.TableSchema;
import com.clickhouse.data.ClickHouseDataProcessor;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseRecord;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public interface DataSet {

    String getName();

    int getSize();

    String getCreateTableString(String tableName);

    ClickHouseFormat getFormat();

    TableSchema getSchema();

    List<ClickHouseFormat> supportedFormats();

    default InputStream getInputStream(ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default InputStream getInputStream(int rowId, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<byte[]> getBytesList(ClickHouseFormat format);

    List<Map<String, Object>> getRows();

    List<ClickHouseRecord> getClickHouseRecords();

    List<Map<String, Object>> getRowsLimit(int numRows);

    List<ClickHouseRecord> getClickHouseRecordsLimit(int numRows);

    List<List<Object>> getRowsOrdered();

    void setClickHouseRecords(List<ClickHouseRecord> records);

    void setClickHouseDataProcessor(ClickHouseDataProcessor dataProcessor);

    ClickHouseDataProcessor getClickHouseDataProcessor();
}
