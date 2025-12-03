package net.chriswareham.giftandgo.model;

import java.util.HashMap;
import java.util.Map;

/**
 * This enumeration describes request origin statuses.
 */
public enum RequestOriginStatus {
    /**
     * The unknown request origin status.
     */
    UNKNOWN("unknown", "Unknown"),
    /**
     * The valid request origin status.
     */
    VALID("valid", "Valid"),
    /**
     * The invalid region request origin status.
     */
    INVALID_REGION("invalid-region", "Invalid region"),
    /**
     * The invalid ISP request origin status.
     */
    INVALID_ISP("invalid-isp", "Invalid ISP");

    /**
     * The map of mnemonics to enumeration values.
     */
    private static final Map<String, RequestOriginStatus> VALUES = new HashMap<>();

    static {
        for (RequestOriginStatus value : values()) {
            VALUES.put(value.mnemonic, value);
        }
    }

    /**
     * Get the value for a mnemonic.
     *
     * @param mnemonic the mnemonic
     * @param defaultValue the default value to return if the mnemonic is invalid
     * @return the value for the mnemonic if it is valid, the default value otherwise
     */
    public static RequestOriginStatus valueOfMnemonic(final String mnemonic, final RequestOriginStatus defaultValue) {
        return VALUES.getOrDefault(mnemonic, defaultValue);
    }

    /**
     * The mnemonic.
     */
    private final String mnemonic;

    /**
     * The description.
     */
    private final String description;

    /**
     * Construct an enumeration value.
     *
     * @param mnemonic the mnemonic
     * @param description the description
     */
    RequestOriginStatus(final String mnemonic, final String description) {
        this.mnemonic = mnemonic;
        this.description = description;
    }

    /**
     * Get the mnemonic.
     *
     * @return the mnemonic
     */
    public String getMnemonic() {
        return mnemonic;
    }

    /**
     * Get the description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Get the description.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return description;
    }
}
