package com.clickhouse.client.api;

public class ServerException extends ClickHouseException {

    public static final int CODE_UNKNOWN = 0;

    public static final int TABLE_NOT_FOUND = 60;

    public static final int UNKNOWN_SETTING = 115;

    private final int code;

    private final int transportProtocolCode;

    private final String queryId;

    public ServerException(int code, String message, int transportProtocolCode, String queryId) {
        super(message);
        this.code = code;
        this.transportProtocolCode = transportProtocolCode;
        this.isRetryable = discoverIsRetryable(code, message, transportProtocolCode);
        this.queryId = queryId;
    }

    public int getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTransportProtocolCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRetryable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getQueryId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean discoverIsRetryable(int code, String message, int transportProtocolCode) {
        //Let's check if we have a ServerException to reference the error code
        //https://github.com/ClickHouse/ClickHouse/blob/master/src/Common/ErrorCodes.cpp
        switch(// UNEXPECTED_END_OF_FILE
        code) {
            // UNEXPECTED_END_OF_FILE
            case 3:
            // FILE_DOESNT_EXIST
            case 107:
            // TIMEOUT_EXCEEDED
            case 159:
            // READONLY
            case 164:
            // TOO_MANY_SIMULTANEOUS_QUERIES
            case 202:
            // NO_FREE_CONNECTION
            case 203:
            // SOCKET_TIMEOUT
            case 209:
            // NETWORK_ERROR
            case 210:
            // MEMORY_LIMIT_EXCEEDED
            case 241:
            // TABLE_IS_READ_ONLY
            case 242:
            // TOO_MANY_PARTS
            case 252:
            // TOO_FEW_LIVE_REPLICAS
            case 285:
            // UNKNOWN_STATUS_OF_INSERT
            case 319:
            // SYSTEM_ERROR
            case 425:
            case // KEEPER_EXCEPTION
            999:
                return true;
        }
        ;
        return false;
    }

    /**
     * Not every server code is listed - only most common
     */
    public enum ErrorCodes {

        UNKNOWN(0), TABLE_NOT_FOUND(60), DATABASE_NOT_FOUND(81), UNKNOWN_SETTING(115);

        private int code;

        ErrorCodes(int code) {
            this.code = code;
        }

        public int getCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
