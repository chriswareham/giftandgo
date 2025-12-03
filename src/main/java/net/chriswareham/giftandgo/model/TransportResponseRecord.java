package net.chriswareham.giftandgo.model;

/**
 * This record describes a transport response record.
 *
 * @param name the name of the user
 * @param transportType the type of transport
 * @param topSpeed the top speed
 */
public record TransportResponseRecord(
    String name,
    String transportType,
    double topSpeed
) {
    /**
     * Map a transport request record to a transport response record.
     *
     * @param requestRecord a transport request record
     * @return a transport response record
     */
    public static TransportResponseRecord of(final TransportRequestRecord requestRecord) {
        return new TransportResponseRecord(
            requestRecord.name(),
            requestRecord.transportType(),
            requestRecord.topSpeed()
        );
    }
}
