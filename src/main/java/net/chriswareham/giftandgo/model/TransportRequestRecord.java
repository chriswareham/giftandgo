package net.chriswareham.giftandgo.model;

/**
 * This record describes a transport request record.
 *
 * @param uuid the UUID of the request
 * @param id the ID of the request
 * @param name the name of the user
 * @param likes the user's likes
 * @param transportType the type of transport
 * @param averageSpeed the average speed
 * @param topSpeed the top speed
 */
public record TransportRequestRecord(
    String uuid,
    String id,
    String name,
    String likes,
    String transportType,
    double averageSpeed,
    double topSpeed
) {

}
