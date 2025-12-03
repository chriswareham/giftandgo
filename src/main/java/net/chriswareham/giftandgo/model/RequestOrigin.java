package net.chriswareham.giftandgo.model;

/**
 * This record describes a request origin.
 *
 * @param countryCode the two letter country code of the request origin
 * @param isp the ISP of the request origin
 * @param status the status of the request origin
 */
public record RequestOrigin(
    String countryCode,
    String isp,
    RequestOriginStatus status
) {

}
