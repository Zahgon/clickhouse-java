package com.clickhouse.client.api.transport;

import com.clickhouse.client.api.ClientMisconfigurationException;
import java.net.URI;
import java.net.URL;

public class HttpEndpoint implements Endpoint {

    // only communication part
    private final URI uri;

    private final String info;

    private final boolean secure;

    private final String host;

    private final int port;

    private final String path;

    public HttpEndpoint(String host, int port, boolean secure, String path) {
        this.host = host;
        this.port = port;
        this.secure = secure;
        if (path != null && !path.isEmpty()) {
            // Ensure basePath starts with /
            this.path = path.startsWith("/") ? path : "/" + path;
        } else {
            this.path = "/";
        }
        // Use URI constructor to properly handle encoding of path segments
        // Encode path segments separately to preserve slashes
        try {
            this.uri = new URI(secure ? "https" : "http", null, host, port, this.path, null, null);
        } catch (Exception e) {
            throw new ClientMisconfigurationException("Failed to create endpoint URL", e);
        }
        this.info = uri.toString();
    }

    @Override
    public URI getURI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSecure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
