package net.chriswareham.giftandgo.util;

/**
 * Utility methods for doubles.
 */
public final class DoubleUtils {
    /**
     * Parse a double from a string.
     *
     * @param str the string to parse a double from
     * @return a double or null if a double cannot be parsed from the string
     */
    public static Double parse(final String str) {
        return parse(str, null);
    }

    /**
     * Parse a double from a string.
     *
     * @param str the string to parse a double from
     * @param defaultValue the default value if a double cannot be parsed from the string
     * @return a double or the default value if a double cannot be parsed from the string
     */
    public static Double parse(final String str, final Double defaultValue) {
        if (str == null || str.isBlank()) {
            return defaultValue;
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException exception) {
            return defaultValue;
        }
    }

    /**
     * Private constructor to prevent instantiation of utility class.
     */
    private DoubleUtils() {
        super();
    }
}
