package com.clickhouse.client;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Summary of ClickHouse response.
 */
@Deprecated
public class ClickHouseResponseSummary implements Serializable {

    private static final long serialVersionUID = 6241261266635143197L;

    static final String ERROR_CANNOT_UPDATE = "Sealed summary cannot be updated";

    public static final ClickHouseResponseSummary EMPTY = new ClickHouseResponseSummary(null, null, true);

    /**
     * Progress of a query.
     */
    public static final class Progress implements Serializable {

        private static final long serialVersionUID = -1447066780591278108L;

        static final Progress EMPTY = new Progress(0L, 0L, 0L, 0L, 0L, 0L, 0L, "");

        private final long read_rows;

        private final long read_bytes;

        private final long total_rows_to_read;

        private final long written_rows;

        private final long written_bytes;

        private final long elapsed_time;

        private final long result_rows;

        private final String query_id;

        /**
         * Default constructor.
         *
         * @param read_rows          Number of rows read
         * @param read_bytes         Volume of data read in bytes
         * @param total_rows_to_read Total number of rows to be read
         * @param written_rows       Number of rows written
         * @param written_bytes      Volume of data written in bytes
         * @param elapsed_time       Query processing time in (ns)
         * @param result_rows        Number of rows in the result
         */
        public Progress(long read_rows, long read_bytes, long total_rows_to_read, long written_rows, long written_bytes, long elapsed_time, long result_rows) {
            this(read_rows, read_bytes, total_rows_to_read, written_rows, written_bytes, elapsed_time, result_rows, "");
        }

        /**
         * Default constructor.
         *
         * @param read_rows          Number of rows read
         * @param read_bytes         Volume of data read in bytes
         * @param total_rows_to_read Total number of rows to be read
         * @param written_rows       Number of rows written
         * @param written_bytes      Volume of data written in bytes
         * @param elapsed_time       Query processing time in (ns)
         * @param result_rows        Number of rows in the result
         * @param query_id           Query ID
         */
        public Progress(long read_rows, long read_bytes, long total_rows_to_read, long written_rows, long written_bytes, long elapsed_time, long result_rows, String query_id) {
            this.read_rows = read_rows;
            this.read_bytes = read_bytes;
            this.total_rows_to_read = total_rows_to_read;
            this.written_rows = written_rows;
            this.written_bytes = written_bytes;
            this.elapsed_time = elapsed_time;
            this.result_rows = result_rows;
            this.query_id = query_id;
        }

        public long getReadRows() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getReadBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getTotalRowsToRead() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getWrittenRows() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getWrittenBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getElapsedTime() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getResultRows() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getQueryId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Progress add(Progress progress) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Statistics of a query.
     */
    public static class Statistics implements Serializable {

        private static final long serialVersionUID = -7744796632866829161L;

        static final Statistics EMPTY = new Statistics(0L, 0L, 0L, false, 0L);

        private final long rows;

        private final long blocks;

        private final long allocated_bytes;

        private final boolean applied_limit;

        private final long rows_before_limit;

        /**
         * Default constructor.
         *
         * @param rows              total number of output rows
         * @param blocks            total number of blocks
         * @param allocated_bytes   allocated bytes
         * @param applied_limit     whether limit was applied or not
         * @param rows_before_limit minimal number of rows there would have been
         *                          without LIMIT
         */
        public Statistics(long rows, long blocks, long allocated_bytes, boolean applied_limit, long rows_before_limit) {
            this.rows = rows;
            this.blocks = blocks;
            this.allocated_bytes = allocated_bytes;
            this.applied_limit = applied_limit;
            this.rows_before_limit = rows_before_limit;
        }

        public long getRows() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getBlocks() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getAllocatedBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean hasAppliedLimit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getRowsBeforeLimit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Statistics add(Statistics stats) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private final AtomicReference<Progress> progress;

    private final AtomicReference<Statistics> stats;

    private final AtomicInteger updates;

    private volatile boolean sealed;

    /**
     * Default constructor.
     *
     * @param progress progress which may or may not be null
     * @param stats    statistics which may or may not be null
     */
    public ClickHouseResponseSummary(Progress progress, Statistics stats) {
        this(progress, stats, false);
    }

    /**
     * Default constructor.
     *
     * @param progress progress which may or may not be null
     * @param stats    statistics which may or may not be null
     * @param sealed   whether the summary is sealed
     */
    protected ClickHouseResponseSummary(Progress progress, Statistics stats, boolean sealed) {
        if (progress == null) {
            progress = Progress.EMPTY;
        }
        if (stats == null) {
            stats = Statistics.EMPTY;
        }
        this.progress = new AtomicReference<>(progress);
        this.stats = new AtomicReference<>(stats);
        this.updates = new AtomicInteger(progress.isEmpty() && stats.isEmpty() ? 0 : 1);
        this.sealed = sealed;
    }

    public void seal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int update() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update(Progress progress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Progress progress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update(Statistics stats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Statistics stats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(ClickHouseResponseSummary summary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Progress getProgress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Statistics getStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getReadRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getReadBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotalRowsToRead() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getWrittenRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getWrittenBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getUpdateCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getElapsedTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getResultRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getQueryId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
