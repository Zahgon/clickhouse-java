package com.clickhouse.client.http;

import com.clickhouse.client.AbstractClient;
import com.clickhouse.client.ClickHouseConfig;
import com.clickhouse.client.ClickHouseException;
import com.clickhouse.client.ClickHouseNode;
import com.clickhouse.client.ClickHouseProtocol;
import com.clickhouse.client.ClickHouseRequest;
import com.clickhouse.client.ClickHouseResponse;
import com.clickhouse.client.ClickHouseStreamResponse;
import com.clickhouse.client.ClickHouseTransaction;
import com.clickhouse.client.http.config.ClickHouseHttpOption;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.logging.Logger;
import com.clickhouse.logging.LoggerFactory;
import java.io.IOException;
import java.io.Serializable;
import java.io.UncheckedIOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.stream.Collectors;

@Deprecated
public class ClickHouseHttpClient extends AbstractClient<ClickHouseHttpConnection> {

    private static final Logger log = LoggerFactory.getLogger(ClickHouseHttpClient.class);

    static final List<ClickHouseProtocol> SUPPORTED = Collections.singletonList(ClickHouseProtocol.HTTP);

    public static class HostNameAndAddress {

        public String hostName;

        public String address;
    }

    private static HostNameAndAddress getLocalHost() {
        // get local address but not localhost
        HostNameAndAddress hostNameAndAddress = new HostNameAndAddress();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            outer: for (NetworkInterface ni : Collections.list(networkInterfaces)) {
                Enumeration<InetAddress> inetAddresses = ni.getInetAddresses();
                for (InetAddress ia : Collections.list(inetAddresses)) {
                    // We just use the first non-loopback address
                    if (!ia.isLoopbackAddress() && !ia.isLinkLocalAddress()) {
                        hostNameAndAddress.address = ia.getHostAddress();
                        hostNameAndAddress.hostName = ia.getCanonicalHostName();
                        break outer;
                    }
                }
            }
        } catch (SocketException e) {
            // ignore
        }
        return hostNameAndAddress;
    }

    public static String getReferer(ClickHouseConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HostNameAndAddress LOCAL_HOST = null;

    public ClickHouseHttpClient() {
        synchronized (this) {
            if (LOCAL_HOST == null)
                LOCAL_HOST = getLocalHost();
        }
    }

    protected ConcurrentSkipListSet<String> roles = new ConcurrentSkipListSet<>();

    @Override
    protected boolean checkConnection(ClickHouseHttpConnection connection, ClickHouseNode requestServer, ClickHouseNode currentServer, ClickHouseRequest<?> request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean checkHealth(ClickHouseNode server, int timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Collection<ClickHouseProtocol> getSupportedProtocols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ClickHouseHttpConnection newConnection(ClickHouseHttpConnection connection, ClickHouseNode server, ClickHouseRequest<?> request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void closeConnection(ClickHouseHttpConnection connection, boolean force) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String buildQueryParams(Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, Serializable> buildAdditionalReqParams(ClickHouseRequest<?> sealedRequest) {
        ClickHouseConfig config = sealedRequest.getConfig();
        if (config.getBoolOption(ClickHouseHttpOption.REMEMBER_LAST_SET_ROLES)) {
            if (!(sealedRequest.hasSetting("_set_roles_stmt") || roles.isEmpty())) {
                return Collections.singletonMap("_roles", roles);
            }
        }
        return Collections.emptyMap();
    }

    @Override
    protected ClickHouseResponse send(ClickHouseRequest<?> sealedRequest) throws ClickHouseException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Class<? extends ClickHouseOption> getOptionClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void rememberRoles(Set<String> requestedRoles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getRoles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearRoles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
