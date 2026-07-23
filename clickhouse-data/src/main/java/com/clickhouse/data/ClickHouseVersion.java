package com.clickhouse.data;

import java.io.Serializable;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Immutable ClickHouse version, which takes the form
 * {@code Year(Major).Feature(Minor).Maintenance(Patch).Build}. Prefix like 'v'
 * and suffix like '-[testing|stable|lts]' will be ignored in parsing and
 * comparison.
 */
@Deprecated
public final class ClickHouseVersion implements Comparable<ClickHouseVersion>, Serializable {

    private static final long serialVersionUID = 6721014333437055314L;

    private static final String STR_LATEST = "latest";

    private static final ClickHouseVersion defaultVersion = new ClickHouseVersion(false, 0, 0, 0, 0);

    private static final ClickHouseVersion latestVersion = new ClickHouseVersion(true, 0, 0, 0, 0);

    private static final ClickHouseCache<String, ClickHouseVersion> versionCache = ClickHouseCache.create(100, 300, ClickHouseVersion::parseVersion);

    @SuppressWarnings({ "squid:S5843", "squid:S5857" })
    private static final Pattern versionPattern = Pattern.compile("^(?:.*?[\\s:])?(\\d+)(?:\\s*\\.\\s*(\\d+))?(?:\\s*\\.\\s*(\\d+))?(?:\\s*\\.\\s*(\\d+))?(?:|[\\.\\s].*)", Pattern.DOTALL);

    public static boolean check(String version, String range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int compare(String fromVersion, String toVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseVersion of(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClickHouseVersion of(int yearOrMajor, int... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static ClickHouseVersion parseVersion(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final boolean latest;

    // major
    private final int year;

    // minor
    private final int feature;

    // patch
    private final int maintenance;

    private final int build;

    protected ClickHouseVersion(boolean latest, int year, int feature, int maintenance, int build) {
        this.latest = latest;
        if (latest) {
            this.year = 0;
            this.feature = 0;
            this.maintenance = 0;
            this.build = 0;
        } else {
            this.year = year > 0 ? year : 0;
            this.feature = feature > 0 ? feature : 0;
            this.maintenance = maintenance > 0 ? maintenance : 0;
            this.build = build > 0 ? build : 0;
        }
    }

    protected int compareTo(ClickHouseVersion o, boolean sameSeriesComparison) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean belongsTo(ClickHouseVersion version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean belongsTo(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLatest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getYear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFeatureRelease() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaintenanceRelease() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBuilderNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMajorVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinorVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNewerOrEqualTo(ClickHouseVersion version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNewerOrEqualTo(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNewerThan(ClickHouseVersion version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNewerThan(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOlderOrEqualTo(ClickHouseVersion version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOlderOrEqualTo(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOlderThan(ClickHouseVersion version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOlderThan(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean check(String range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(ClickHouseVersion o) {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
