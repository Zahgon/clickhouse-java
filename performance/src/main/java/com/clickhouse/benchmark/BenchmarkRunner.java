package com.clickhouse.benchmark;

import com.clickhouse.benchmark.clients.Compression;
import com.clickhouse.benchmark.clients.ConcurrentInsertClient;
import com.clickhouse.benchmark.clients.ConcurrentQueryClient;
import com.clickhouse.benchmark.clients.Deserializers;
import com.clickhouse.benchmark.clients.InsertClient;
import com.clickhouse.benchmark.clients.JDBCInsert;
import com.clickhouse.benchmark.clients.JDBCQuery;
import com.clickhouse.benchmark.clients.MixedWorkload;
import com.clickhouse.benchmark.clients.QueryClient;
import com.clickhouse.benchmark.clients.Serializers;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.profile.GCProfiler;
import org.openjdk.jmh.profile.MemPoolProfiler;
import org.openjdk.jmh.results.format.ResultFormatType;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.ChainedOptionsBuilder;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import org.openjdk.jmh.runner.options.TimeValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import static com.clickhouse.benchmark.TestEnvironment.isCloud;

public class BenchmarkRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(BenchmarkRunner.class);

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Map<String, String> BENCHMARK_FLAGS = buildBenchmarkFlags();

    private static Map<String, String> buildBenchmarkFlags() {
        HashMap<String, String> map = new HashMap<>();
        map.put("q", QueryClient.class.getName());
        map.put("i", InsertClient.class.getName());
        map.put("cq", ConcurrentQueryClient.class.getName());
        map.put("ci", ConcurrentInsertClient.class.getName());
        map.put("lz", Compression.class.getName());
        map.put("reader", Deserializers.class.getName());
        map.put("writer", Serializers.class.getName());
        map.put("mixed", MixedWorkload.class.getName());
        map.put("jq", JDBCQuery.class.getName());
        map.put("ji", JDBCInsert.class.getName());
        return map;
    }

    private static Map<String, String> parseArgs(String[] args) {
        Map<String, String> options = new HashMap<>();
        for (int i = 0; i < args.length; i += 2) {
            options.put(args[i], args[i + 1]);
        }
        return options;
    }
}
