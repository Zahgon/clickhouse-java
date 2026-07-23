package com.clickhouse.client.api.data_formats.internal;

import com.clickhouse.client.api.metrics.OperationMetrics;
import com.clickhouse.client.api.metrics.ServerMetrics;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ProcessParser {

    private static final String[] SUMMARY_FIELDS = { "read_rows", "read_bytes", "written_rows", "written_bytes", "total_rows_to_read", "elapsed_ns", "result_rows" };

    private static final ServerMetrics[] SUMMARY_METRICS = { ServerMetrics.NUM_ROWS_READ, ServerMetrics.NUM_BYTES_READ, ServerMetrics.NUM_ROWS_WRITTEN, ServerMetrics.NUM_BYTES_WRITTEN, ServerMetrics.TOTAL_ROWS_TO_READ, ServerMetrics.ELAPSED_TIME, ServerMetrics.RESULT_ROWS };

    public static void parseSummary(String text, OperationMetrics metrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, Long> parse(String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
