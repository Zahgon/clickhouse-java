package com.clickhouse.client.api.internal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;

/**
 * Environment utility class.
 */
public class EnvUtils {

    private static final Logger LOG = LoggerFactory.getLogger(EnvUtils.class);

    public static String getLocalhostNameOrAddress(final boolean returnAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
