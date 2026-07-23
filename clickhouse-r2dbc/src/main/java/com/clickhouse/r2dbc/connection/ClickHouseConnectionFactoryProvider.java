package com.clickhouse.r2dbc.connection;

import com.clickhouse.client.ClickHouseClient;
import com.clickhouse.client.ClickHouseNodes;
import com.clickhouse.client.ClickHouseProtocol;
import com.clickhouse.client.config.ClickHouseClientOption;
import com.clickhouse.client.config.ClickHouseDefaults;
import com.clickhouse.client.http.config.ClickHouseHttpOption;
import com.clickhouse.config.ClickHouseOption;
import com.clickhouse.data.ClickHouseUtils;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.ConnectionFactoryOptions;
import io.r2dbc.spi.Option;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.Set;
import static io.r2dbc.spi.ConnectionFactoryOptions.DATABASE;
import static io.r2dbc.spi.ConnectionFactoryOptions.DRIVER;
import static io.r2dbc.spi.ConnectionFactoryOptions.HOST;
import static io.r2dbc.spi.ConnectionFactoryOptions.PASSWORD;
import static io.r2dbc.spi.ConnectionFactoryOptions.PORT;
import static io.r2dbc.spi.ConnectionFactoryOptions.PROTOCOL;
import static io.r2dbc.spi.ConnectionFactoryOptions.SSL;
import static io.r2dbc.spi.ConnectionFactoryOptions.USER;

public class ClickHouseConnectionFactoryProvider implements io.r2dbc.spi.ConnectionFactoryProvider {

    /**
     * The name of the driver used for discovery, should not be changed.
     */
    public static final String CLICKHOUSE_DRIVER = "clickhouse";

    /**
     * Data format option.
     */
    public static final Option<String> FORMAT = Option.valueOf(ClickHouseClientOption.FORMAT.getKey());

    private static final List<Option<?>> connQueryParams;

    static {
        Set<Option<?>> allOptions = new LinkedHashSet<>();
        for (ClickHouseOption option : ClickHouseClientOption.values()) {
            allOptions.add(Option.valueOf(option.getKey()));
        }
        try {
            for (ClickHouseClient client : ServiceLoader.load(ClickHouseClient.class, ClickHouseConnectionFactoryProvider.class.getClassLoader())) {
                for (ClickHouseOption option : client.getOptionClass().getEnumConstants()) {
                    allOptions.add(Option.valueOf(option.getKey()));
                }
            }
        } catch (Exception e) {
            // ignore
        }
        allOptions.add(Option.valueOf("custom_http_params"));
        connQueryParams = Collections.unmodifiableList(new ArrayList<>(allOptions));
    }

    private String getOptionValueAsString(ConnectionFactoryOptions cfOpt, Option<?> option, Serializable defaultValue) {
        Object value = cfOpt.getValue(option);
        return value != null ? value.toString() : defaultValue.toString();
    }

    private String getHosts(ConnectionFactoryOptions cfOpt) {
        String hosts = getOptionValueAsString(cfOpt, HOST, ClickHouseDefaults.HOST.getEffectiveDefaultValue());
        if (!hosts.contains(",") && !hosts.contains(":")) {
            return hosts + ":" + cfOpt.getValue(PORT);
        }
        return hosts;
    }

    @Override
    public ConnectionFactory create(ConnectionFactoryOptions cfOpt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supports(ConnectionFactoryOptions connectionFactoryOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDriver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
