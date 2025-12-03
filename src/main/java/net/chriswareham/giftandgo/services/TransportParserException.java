package net.chriswareham.giftandgo.services;

/**
 * This class describes an exception thrown when errors are encountered parsing
 * a transport file.
 */
public class TransportParserException extends Exception {
    /**
     * The serial version UID.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Creates a new instance with a detail message.
     *
     * @param message the detail message
     */
    public TransportParserException(final String message) {
        super(message);
    }

    /**
     * Creates a new instance with a detail message and cause.
     *
     * @param message the detail message
     * @param cause the cause
     */
    public TransportParserException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
