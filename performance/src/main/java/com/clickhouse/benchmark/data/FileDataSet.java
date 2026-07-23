package com.clickhouse.benchmark.data;

import com.clickhouse.client.api.metadata.TableSchema;
import com.clickhouse.data.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.BufferedReader;
import java.io.File;
import java.util.*;

public class FileDataSet implements DataSet {

    private static final Logger LOGGER = LoggerFactory.getLogger(FileDataSet.class);

    private final String name;

    private final String createTableStmt;

    private TableSchema schema = null;

    private final Map<String, String> metadata = new HashMap<>();

    private List<byte[]> lines = null;

    private List<Map<String, Object>> data;

    private List<List<Object>> dataOrdered;

    public FileDataSet(String filePath, int limit) {
        LOGGER.info("Reading file {}", filePath);
        File srcFile = new File(filePath);
        try (BufferedReader r = new BufferedReader(new java.io.FileReader(srcFile))) {
            String line;
            String name = null;
            StringBuilder createStatement = null;
            boolean doneCreateStatement = false;
            boolean isMetadata = false;
            boolean isData = false;
            int lineNumber = 0;
            while ((line = r.readLine()) != null) {
                if (name == null) {
                    name = line.trim();
                } else if (line.startsWith("--Create Table Statement")) {
                    createStatement = new StringBuilder();
                } else if (line.startsWith("--End Create Table Statement")) {
                    doneCreateStatement = true;
                } else if (!doneCreateStatement && createStatement != null) {
                    createStatement.append(line).append("\n");
                } else if (line.startsWith("--Metadata")) {
                    isMetadata = true;
                } else if (line.startsWith("--End Metadata")) {
                    isMetadata = false;
                } else if (isMetadata) {
                    String[] parts = line.split("=");
                    metadata.put(parts[0].toLowerCase().trim(), parts[1].trim());
                } else if (line.startsWith("DATA>>")) {
                    //Integer.parseInt(metadata.get("rows"))
                    lines = new ArrayList<>(limit);
                    isData = true;
                } else if (isData) {
                    if (lineNumber++ < limit) {
                        //If limit > rows in file, we'll just read all the rows.
                        // not optimal but ok for now.
                        line = line + "\n";
                        lines.add(line.getBytes());
                    }
                } else {
                    throw new IllegalArgumentException("Invalid file format: " + srcFile.getAbsolutePath());
                }
            }
            this.name = name;
            this.createTableStmt = createStatement != null ? createStatement.toString() : null;
            //            this.schema = DataSets.parseSchema(createTableStmt);
            LOGGER.info("Read {} lines from {}", lines.size(), srcFile.getAbsolutePath());
        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to read file: " + srcFile.getAbsolutePath(), e);
        }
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

    @Override
    public List<Map<String, Object>> getRowsLimit(int numRows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ClickHouseRecord> getClickHouseRecordsLimit(int numRows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<List<Object>> getRowsOrdered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClickHouseFormat getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<ClickHouseRecord> clickHouseRecords;

    @Override
    public List<ClickHouseRecord> getClickHouseRecords() {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
