package com.clickhouse.benchmark.data;

import com.clickhouse.data.ClickHouseFormat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DataSets {

    private static final Logger LOGGER = LoggerFactory.getLogger(DataSets.class);

    private static final Map<String, DataSet> sets;

    static {
        sets = Map.of("simple", new SimpleDataSet());
    }

    public static DataSet from(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<byte[]> convert(List<Map<String, Object>> data, ClickHouseFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
