package com.clickhouse.examples.formats;

import com.clickhouse.client.ClickHouseClient;
import com.clickhouse.client.ClickHouseConfig;
import com.clickhouse.client.ClickHouseCredentials;
import com.clickhouse.client.ClickHouseException;
import com.clickhouse.client.ClickHouseNode;
import com.clickhouse.client.ClickHouseNodeSelector;
import com.clickhouse.client.ClickHouseProtocol;
import com.clickhouse.client.ClickHouseRequest;
import com.clickhouse.client.ClickHouseResponse;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.client.http.config.ClickHouseHttpOption;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseInputStream;
import com.clickhouse.examples.protos.UIEvent;
import com.google.protobuf.Message;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ProtobufMain {

    private static final Logger log = Logger.getLogger(ProtobufMain.class.getName());

    public void write(List<Message> messages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Message> read() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseClient getClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClickHouseNode getServer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
