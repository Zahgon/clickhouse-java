package com.clickhouse.client;

import java.io.Serializable;
import java.util.Objects;
import com.clickhouse.data.ClickHouseChecker;

/**
 * This encapsulates access token, certificate or user name password combination
 * for accessing ClickHouse.
 */
@Deprecated
public class ClickHouseCredentials implements Serializable {

    private static final long serialVersionUID = -8883041793709590486L;

    private final String accessToken;

    private final String userName;

    private final String password;

    // TODO sslCert
    public static ClickHouseCredentials fromAccessToken(String accessToken) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseCredentials fromUserAndPassword(String userName, String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct credentials object using access token.
     *
     * @param accessToken access token
     */
    protected ClickHouseCredentials(String accessToken) {
        this.accessToken = ClickHouseChecker.nonNull(accessToken, "accessToken");
        this.userName = null;
        this.password = null;
    }

    /**
     * Construct credentials using user name and password.
     *
     * @param userName user name
     * @param password password
     */
    protected ClickHouseCredentials(String userName, String password) {
        this.accessToken = null;
        this.userName = ClickHouseChecker.nonBlank(userName, "userName");
        this.password = password != null ? password : "";
    }

    public boolean useAccessToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAccessToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUserName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
