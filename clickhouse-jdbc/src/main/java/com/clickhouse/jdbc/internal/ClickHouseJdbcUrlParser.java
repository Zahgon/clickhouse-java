package com.clickhouse.jdbc.internal;

import java.net.URISyntaxException;
import java.sql.SQLException;
import java.util.Properties;
import com.clickhouse.client.ClickHouseCredentials;
import com.clickhouse.client.ClickHouseNode;
import com.clickhouse.client.ClickHouseNodes;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.client.config.ClickHouseDefaults;
import com.clickhouse.data.ClickHouseChecker;
import com.clickhouse.data.ClickHouseFormat;
import com.clickhouse.data.ClickHouseUtils;
import com.clickhouse.jdbc.JdbcConfig;
import com.clickhouse.jdbc.SqlExceptionUtils;

@Deprecated
public class ClickHouseJdbcUrlParser {

    public static class ConnectionInfo {

        private final String cacheKey;

        private final ClickHouseCredentials credentials;

        private final ClickHouseNodes nodes;

        private final JdbcConfig jdbcConf;

        private final Properties props;

        protected ConnectionInfo(String cacheKey, ClickHouseNodes nodes, Properties props) {
            this.cacheKey = cacheKey;
            this.nodes = nodes;
            this.jdbcConf = new JdbcConfig(props);
            this.props = props;
            ClickHouseCredentials c = nodes.getTemplate().getCredentials().orElse(null);
            if (props != null && !props.isEmpty()) {
                String user = props.getProperty(ClickHouseDefaults.USER.getKey(), "");
                String passwd = props.getProperty(ClickHouseDefaults.PASSWORD.getKey(), "");
                if (!ClickHouseChecker.isNullOrEmpty(user)) {
                    c = ClickHouseCredentials.fromUserAndPassword(user, passwd);
                }
            }
            this.credentials = c;
        }

        public ClickHouseCredentials getDefaultCredentials() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets selected server.
         *
         * @return non-null selected server
         * @deprecated will be removed in 0.5, please use {@link #getNodes()}
         *             instead
         */
        @Deprecated
        public ClickHouseNode getServer() {
            return nodes.apply(nodes.getNodeSelector());
        }

        public JdbcConfig getJdbcConfig() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ClickHouseNodes getNodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Properties getProperties() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // URL pattern:
    // jdbc:(clickhouse|ch)[:(grpc|http|tcp)]://host[:port][/db][?param1=value1&param2=value2]
    public static final String JDBC_PREFIX = "jdbc:";

    public static final String JDBC_CLICKHOUSE_PREFIX = JDBC_PREFIX + "clickhouse:";

    public static final String JDBC_ABBREVIATION_PREFIX = JDBC_PREFIX + "ch:";

    static Properties newProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConnectionInfo parse(String jdbcUrl, Properties defaults) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ClickHouseJdbcUrlParser() {
    }
}
