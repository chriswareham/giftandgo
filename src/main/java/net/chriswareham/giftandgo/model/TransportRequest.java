package net.chriswareham.giftandgo.model;

import java.time.LocalDateTime;

/**
 * This record describes a transport request.
 *
 * @param uri the URI of the request
 * @param statusCode the status code the request resulted in
 * @param ipAddress the IP address the request was from
 * @param countryCode the country code the request originated from
 * @param provider the provider (typically an ISP) the request originated from
 * @param duration the duration of the request
 * @param created the created timestamp of the request
 */
public record TransportRequest(
    String uri,
    int statusCode,
    String ipAddress,
    String countryCode,
    String provider,
    long duration,
    LocalDateTime created
) {

}
