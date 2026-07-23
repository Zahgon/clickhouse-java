package com.clickhouse.data;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public final class ClickHouseUtils {

    private static final boolean IS_UNIX;

    private static final boolean IS_WINDOWS;

    private static final String HOME_DIR;

    static {
        final String osName = System.getProperty("os.name", "");
        // https://github.com/apache/commons-lang/blob/5a3904c8678574a4ddb8502ebbc606be1091fb3f/src/main/java/org/apache/commons/lang3/SystemUtils.java#L1370
        IS_UNIX = osName.startsWith("AIX") || osName.startsWith("HP-UX") || osName.startsWith("OS/400") || osName.startsWith("Irix") || osName.startsWith("Linux") || osName.startsWith("LINUX") || osName.startsWith("Mac OS X") || osName.startsWith("Solaris") || osName.startsWith("SunOS") || osName.startsWith("FreeBSD") || osName.startsWith("OpenBSD") || osName.startsWith("NetBSD");
        IS_WINDOWS = osName.toLowerCase(Locale.ROOT).contains("windows");
        HOME_DIR = IS_WINDOWS ? Paths.get(System.getenv("APPDATA"), "clickhouse").toFile().getAbsolutePath() : Paths.get(System.getProperty("user.home"), ".clickhouse").toFile().getAbsolutePath();
    }

    /**
     * Default charset.
     */
    public static final String DEFAULT_CHARSET = StandardCharsets.UTF_8.name();

    public static final int MIN_CORE_THREADS = 4;

    public static final CompletableFuture<Void> NULL_FUTURE = CompletableFuture.completedFuture(null);

    public static final Supplier<?> NULL_SUPPLIER = () -> null;

    public static final String VARIABLE_PREFIX = "{{";

    public static final String VARIABLE_SUFFIX = "}}";

    private static <T> T findFirstService(Class<? extends T> serviceInterface) {
        ClickHouseChecker.nonNull(serviceInterface, "serviceInterface");
        T service = null;
        for (T s : ServiceLoader.load(serviceInterface, ClickHouseUtils.class.getClassLoader())) {
            if (s != null) {
                service = s;
                break;
            }
        }
        return service;
    }

    public static String applyVariables(String template, UnaryOperator<String> applyFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String applyVariables(String template, Map<String, String> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static File createTempFile() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static File createTempFile(String prefix, String suffix) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static File createTempFile(String prefix, String suffix, boolean deleteOnExit) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String decode(String encodedString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String encode(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, String> extractParameters(String query, Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T newInstance(String className, Class<T> returnType, Class<?> callerClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path getFile(String file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Path> findFiles(String pattern, String... paths) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJavaByteArrayExpression(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExecutorService newThreadPool(Object owner, int maxThreads, int maxRequests) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExecutorService newThreadPool(Object owner, int coreThreads, int maxThreads, int maxRequests, long keepAliveTimeoutMs, boolean allowCoreThreadTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isCloseBracket(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isOpenBracket(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isQuote(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSeparator(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String escape(String str, char quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String unescape(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(String template, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String normalizeDirectory(String dir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int readJsonArray(String json, List<Object> array, int startIndex, int len) {
        StringBuilder builder = new StringBuilder();
        // skip the first bracket
        for (int i = startIndex + 1; i < len; i++) {
            char ch = json.charAt(i);
            if (Character.isWhitespace(ch) || ch == ',' || ch == ':') {
                continue;
            } else if (ch == '"') {
                i = readUnescapedJsonString(json, builder, i, len) - 1;
                array.add(builder.toString());
                builder.setLength(0);
            } else if (ch == '-' || (ch >= '0' && ch <= '9')) {
                List<Object> list = new ArrayList<>(1);
                i = readJsonNumber(json, list, i, len) - 1;
                array.add(list.get(0));
                builder.setLength(0);
            } else if (ch == '{') {
                Map<String, Object> map = new LinkedHashMap<>();
                i = readJsonObject(json, map, i, len) - 1;
                array.add(map);
            } else if (ch == '[') {
                List<Object> list = new LinkedList<>();
                i = readJsonArray(json, list, i, len) - 1;
                array.add(list.toArray(new Object[0]));
            } else if (ch == ']') {
                return i + 1;
            } else {
                List<Object> list = new ArrayList<>(1);
                i = readJsonConstants(json, list, i, len) - 1;
                array.add(list.get(0));
            }
        }
        return len;
    }

    private static int readJsonConstants(String json, List<Object> value, int startIndex, int len) {
        String c = "null";
        if (json.indexOf(c, startIndex) == startIndex) {
            value.add(null);
        } else if (json.indexOf(c = "false", startIndex) == startIndex) {
            value.add(Boolean.FALSE);
        } else if (json.indexOf(c = "true", startIndex) == startIndex) {
            value.add(Boolean.TRUE);
        } else {
            throw new IllegalArgumentException(format("Expect one of 'null', 'false', 'true' but we got '%s'", json.substring(startIndex, Math.min(startIndex + 5, len))));
        }
        return startIndex + c.length();
    }

    private static int readJsonNumber(String json, List<Object> value, int startIndex, int len) {
        int endIndex = len;
        StringBuilder builder = new StringBuilder().append(json.charAt(startIndex));
        boolean hasDot = false;
        boolean hasExp = false;
        // add first digit
        for (int i = startIndex + 1; i < len; i++) {
            char n = json.charAt(i);
            if (n >= '0' && n <= '9') {
                builder.append(n);
            } else if (!hasDot && n == '.') {
                hasDot = true;
                builder.append(n);
            } else if (!hasExp && (n == 'e' || n == 'E')) {
                hasDot = true;
                hasExp = true;
                builder.append(n);
                if (i + 1 < len) {
                    char next = json.charAt(i + 1);
                    if (next == '+' || next == '-') {
                        builder.append(next);
                        i++;
                    }
                }
                boolean hasNum = false;
                for (int j = i + 1; j < len; j++) {
                    char next = json.charAt(j);
                    if (next >= '0' && next <= '9') {
                        hasNum = true;
                        builder.append(next);
                    } else {
                        if (!hasNum) {
                            throw new IllegalArgumentException("Expect number after exponent at " + i);
                        }
                        endIndex = j + 1;
                        break;
                    }
                }
                break;
            } else {
                endIndex = i;
                break;
            }
        }
        if (hasDot) {
            if (hasExp || builder.length() >= 21) {
                value.add(new BigDecimal(builder.toString()));
            } else if (builder.length() >= 11) {
                value.add(Double.parseDouble(builder.toString()));
            } else {
                value.add(Float.parseFloat(builder.toString()));
            }
        } else {
            if (hasExp || builder.length() >= 19) {
                value.add(new BigInteger(builder.toString()));
            } else if (builder.length() >= 10) {
                value.add(Long.parseLong(builder.toString()));
            } else {
                value.add(Integer.parseInt(builder.toString()));
            }
        }
        return endIndex;
    }

    private static int readJsonObject(String json, Map<String, Object> object, int startIndex, int len) {
        StringBuilder builder = new StringBuilder();
        String key = null;
        // skip the first bracket
        for (int i = startIndex + 1; i < len; i++) {
            char ch = json.charAt(i);
            if (Character.isWhitespace(ch) || ch == ',' || ch == ':') {
                continue;
            } else if (ch == '"') {
                i = readUnescapedJsonString(json, builder, i, len) - 1;
                if (key != null) {
                    object.put(key, builder.toString());
                    key = null;
                } else {
                    key = builder.toString();
                }
                builder.setLength(0);
            } else if (ch == '-' || (ch >= '0' && ch <= '9')) {
                if (key == null) {
                    throw new IllegalArgumentException("Key is not available");
                }
                List<Object> list = new ArrayList<>(1);
                i = readJsonNumber(json, list, i, len) - 1;
                object.put(key, list.get(0));
                key = null;
                builder.setLength(0);
            } else if (ch == '{') {
                if (key == null) {
                    throw new IllegalArgumentException("Key is not available");
                }
                Map<String, Object> map = new LinkedHashMap<>();
                i = readJsonObject(json, map, i, len) - 1;
                object.put(key, map);
                key = null;
                builder.setLength(0);
            } else if (ch == '[') {
                if (key == null) {
                    throw new IllegalArgumentException("Key is not available");
                }
                List<Object> list = new LinkedList<>();
                i = readJsonArray(json, list, i, len) - 1;
                key = null;
                object.put(key, list.toArray(new Object[0]));
            } else if (ch == '}') {
                return i + 1;
            } else {
                if (key == null) {
                    throw new IllegalArgumentException("Key is not available");
                }
                List<Object> list = new ArrayList<>(1);
                i = readJsonConstants(json, list, i, len) - 1;
                object.put(key, list.get(0));
                key = null;
            }
        }
        return len;
    }

    private static int readUnescapedJsonString(String json, StringBuilder builder, int startIndex, int len) {
        // skip the first double quote
        for (int i = startIndex + 1; i < len; i++) {
            char c = json.charAt(i);
            if (c == '\\') {
                if (++i < len) {
                    builder.append(json.charAt(i));
                }
            } else if (c == '"') {
                return i + 1;
            } else {
                builder.append(c);
            }
        }
        return len;
    }

    public static String remove(String str, char ch, char... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object parseJson(String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static char getCloseBracket(char openBracket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T getService(Class<? extends T> serviceInterface) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T getService(Class<? extends T> serviceInterface, T defaultService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T getService(Class<? extends T> serviceInterface, Supplier<T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InputStream getFileInputStream(String file) throws FileNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OutputStream getFileOutputStream(String file) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getLeadingComment(String sql) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getProperty(String key, Properties... props) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getProperty(String key, String defaultValue, Properties... props) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int skipBrackets(String args, int startIndex, int len, char bracket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int skipQuotedString(String args, int startIndex, int len, char quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int skipSingleLineComment(String args, int startIndex, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int skipMultiLineComment(String args, int startIndex, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int skipContentsUntil(String args, int startIndex, int len, char... endChars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int skipContentsUntil(String args, int startIndex, int len, String keyword, boolean caseSensitive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int skipContentsUntil(String args, int startIndex, int len, String[] keywords, boolean caseSensitive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readNameOrQuotedString(String args, int startIndex, int len, StringBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readEnumValues(String args, int startIndex, int len, Map<String, Integer> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> readValueArray(String args, int startIndex, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readValueArray(String args, int startIndex, int len, Consumer<String> func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readParameters(String args, int startIndex, int len, List<String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean waitFor(AtomicBoolean flag, long timeout, TimeUnit unit) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ClickHouseUtils() {
    }
}
