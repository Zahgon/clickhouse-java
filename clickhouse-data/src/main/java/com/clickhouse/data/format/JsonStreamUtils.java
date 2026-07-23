package com.clickhouse.data.format;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import com.google.gson.Gson;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

/**
 * Utility class for reading and writing objects in JSON format.
 */
@Deprecated
public final class JsonStreamUtils {

    private static final Gson gson = new Gson();

    public static <T> T readObject(InputStream input, Class<T> clazz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T readObject(InputStream input, Charset charset, Class<T> clazz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T readObject(Reader reader, Class<T> clazz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T readObject(String json, Class<T> clazz) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> void writeObject(OutputStream output, T object) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> void writeObject(OutputStream output, Charset charset, T object) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> void writeObject(Writer writer, T object) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJsonString(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private JsonStreamUtils() {
    }
}
