package com.clickhouse.data;

import com.clickhouse.config.ClickHouseBufferingMode;
import com.clickhouse.config.ClickHouseRenameMethod;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.TimeZone;

@Deprecated
public interface ClickHouseDataConfig extends Serializable {

    static class Wrapped implements ClickHouseDataConfig {

        private static final long serialVersionUID = -8358244156373920188L;

        private final ClickHouseDataConfig config;

        public Wrapped(ClickHouseDataConfig config) {
            this.config = ClickHouseChecker.nonNull(config, TYPE_NAME);
        }

        @Override
        public boolean isAsync() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseFormat getFormat() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getBufferQueueVariation() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getBufferSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getMaxBufferSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getReadBufferSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getWriteBufferSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getReadTimeout() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getWriteTimeout() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseBufferingMode getReadBufferingMode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseBufferingMode getWriteBufferingMode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClickHouseRenameMethod getColumnRenameMethod() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getMaxMapperCache() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getMaxQueuedBuffers() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public TimeZone getTimeZoneForDate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public TimeZone getUseTimeZone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isReuseValueWrapper() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isUseBinaryString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isUseBlockingQueue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isUseCompilation() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isUseObjectsInArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isWidenUnsignedTypes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final String TYPE_NAME = "DataConfig";

    static final boolean DEFAULT_ASYNC = true;

    static final ClickHouseBufferingMode DEFAULT_BUFFERING_MODE = ClickHouseBufferingMode.RESOURCE_EFFICIENT;

    static final int DEFAULT_BUFFER_SIZE = 8192;

    static final int DEFAULT_READ_BUFFER_SIZE = DEFAULT_BUFFER_SIZE;

    static final int DEFAULT_WRITE_BUFFER_SIZE = DEFAULT_BUFFER_SIZE;

    static final int DEFAULT_MAX_BUFFER_SIZE = 128 * DEFAULT_BUFFER_SIZE;

    static final int DEFAULT_MAX_MAPPER_CACHE = 100;

    static final int DEFAULT_MAX_QUEUED_BUFFERS = 512;

    static final int DEFAULT_BUFFER_QUEUE_VARIATION = 100;

    static final ClickHouseRenameMethod DEFAULT_COLUMN_RENAME_METHOD = ClickHouseRenameMethod.NONE;

    static final ClickHouseFormat DEFAULT_FORMAT = ClickHouseFormat.TabSeparated;

    static final boolean DEFAULT_REUSE_VALUE_WRAPPER = true;

    static final boolean DEFAULT_USE_BINARY_STRING = false;

    static final boolean DEFAULT_USE_BLOCKING_QUEUE = false;

    static final boolean DEFAULT_USE_COMPILATION = false;

    static final boolean DEFAULT_USE_OBJECT_IN_ARRAY = false;

    static final boolean DEFAULT_WIDEN_UNSIGNED_TYPE = false;

    static final int DEFAULT_COMPRESS_LEVEL = -1;

    static final int DEFAULT_READ_COMPRESS_LEVEL = DEFAULT_COMPRESS_LEVEL;

    static final int DEFAULT_WRITE_COMPRESS_LEVEL = DEFAULT_COMPRESS_LEVEL;

    // 30 seconds
    static final int DEFAULT_TIMEOUT = 30 * 1000;

    static final RoundingMode DEFAULT_ROUNDING_MODE = RoundingMode.DOWN;

    static int getBufferSize(int bufferSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int getBufferSize(int bufferSize, int defaultSize, int maxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int getDefaultReadBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseFormat getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int getBufferQueueVariation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int getBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int getMaxBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int getReadBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int getWriteBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int getMaxMapperCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int getMaxQueuedBuffers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseBufferingMode getReadBufferingMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseBufferingMode getWriteBufferingMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ClickHouseRenameMethod getColumnRenameMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isReuseValueWrapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isUseBinaryString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isUseBlockingQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isUseCompilation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isUseObjectsInArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isWidenUnsignedTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int getReadTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int getWriteTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets time zone for date values.
     *
     * @return time zone, could be null
     */
    TimeZone getTimeZoneForDate();

    /**
     * Gets preferred time zone.
     *
     * @return non-null preferred time zone
     */
    TimeZone getUseTimeZone();
}
