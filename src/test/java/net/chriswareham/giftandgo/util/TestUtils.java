package net.chriswareham.giftandgo.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * This class provides utility methods for tests.
 */
public final class TestUtils {
    /**
     * Read the contents of a file.
     *
     * @param filename the name of the file to read
     * @return the contents of the file
     * @throws IOException if an error occurs
     */
    public static String readFile(final String filename) throws IOException {
        return readFile(filename, StandardCharsets.UTF_8);
    }

    /**
     * Read the contents of a file.
     *
     * @param filename the name of the file to read
     * @param encoding the encoding of the file to read
     * @return the contents of the file
     * @throws IOException if an error occurs
     */
    public static String readFile(final String filename, final Charset encoding) throws IOException {
        InputStream inputStream = TestUtils.class.getResourceAsStream(filename);
        if (inputStream == null) {
            throw new IllegalArgumentException(filename + " does not exist");
        }
        ByteArrayOutputStream result = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int length;
        while ((length = inputStream.read(buffer)) != -1) {
            result.write(buffer, 0, length);
        }
        return result.toString(encoding.name());
    }

    /**
     * Private constructor to prevent instantiation of utility class.
     */
    private TestUtils() {
        super();
    }
}
