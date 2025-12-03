package net.chriswareham.giftandgo.services;

import net.chriswareham.giftandgo.model.RequestOrigin;

/**
 * This interface describes a service that determines the origin of requests.
 */
public interface RequestOriginService {
    /**
     * Determine the origin of a request.
     *
     * @param ipAddress the IP address of the request
     * @return the origin of the request
     */
    RequestOrigin validate(String ipAddress);
}
