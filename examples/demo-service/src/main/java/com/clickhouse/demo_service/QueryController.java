package com.clickhouse.demo_service;

import com.clickhouse.client.api.Client;
import com.clickhouse.client.api.data_formats.ClickHouseBinaryFormatReader;
import com.clickhouse.client.api.metadata.TableSchema;
import com.clickhouse.client.api.metrics.ClientMetrics;
import com.clickhouse.client.api.query.QueryResponse;
import com.clickhouse.client.api.query.QuerySettings;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.demo_service.data.VirtualDatasetRecord;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.java.Log;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * Class demonstrates using ClickHouse client directly from a service.
 * It avoids JDBC overhead and much easier to use.
 * Data may be streamed from database directly to the service response.
 */
@RestController
@RequestMapping("/dataset")
@Log
public class QueryController {

    private final Client chDirectClient;

    private static final int MAX_LIMIT = 100_000;

    private BasicObjectsPool<ObjectsPreparedCollection<VirtualDatasetRecord>> pool;

    public QueryController(Client chDirectClient) {
        this.chDirectClient = chDirectClient;
    }

    public TableSchema datasetQuerySchema;

    @PostConstruct
    public void setup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Makes query to a {@code system.numbers} that can be used to generate a virtual dataset.
     * Size of the dataset is limited by the {@code limit} parameter.
     */
    private static final String DATASET_QUERY = "SELECT generateUUIDv4() as id, " + "toUInt32(number) as p1, " + "number,  " + "toFloat32(number/100000) as p2, " + "toFloat64(number/100000) as p3" + " FROM system.numbers";

    @GetMapping("/reader")
    public List<VirtualDatasetRecord> directDatasetFetch(@RequestParam(name = "limit", required = false) Integer limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private JsonMapper jsonMapper = new JsonMapper();

    @GetMapping("/json_each_row_in_and_out")
    @ResponseBody
    public void directDataFetchJSONEachRow(HttpServletResponse httpResp, @RequestParam(name = "limit", required = false) Integer limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @GetMapping("/read_to_pojo")
    public CalculationResult directDatasetReadToPojo(@RequestParam(name = "limit", required = false) Integer limit, @RequestParam(name = "cache", required = false) Boolean cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CalculationResult readToPOJO(int limit, boolean cache) {
        final String query = DATASET_QUERY + " LIMIT " + limit;
        List<VirtualDatasetRecord> result = null;
        Supplier<VirtualDatasetRecord> objectsPool = cache ? this.pool.lease() : VirtualDatasetRecord::new;
        try {
            long start = System.nanoTime();
            result = chDirectClient.queryAll(query, VirtualDatasetRecord.class, datasetQuerySchema, objectsPool);
            long duration = System.nanoTime() - start;
            log.info("records: " + result.size() + ", read time: " + TimeUnit.NANOSECONDS.toMillis(duration) + " ms");
            long p1Sum = 0;
            for (VirtualDatasetRecord record : result) {
                p1Sum += record.getP1();
            }
            if (cache) {
                ((ObjectsPreparedCollection<VirtualDatasetRecord>) objectsPool).reset();
            }
            return new CalculationResult(p1Sum);
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch dataset", e);
        } finally {
            if (cache) {
                this.pool.release((ObjectsPreparedCollection<VirtualDatasetRecord>) objectsPool);
            }
        }
    }
}
