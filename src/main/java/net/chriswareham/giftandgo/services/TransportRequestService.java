package net.chriswareham.giftandgo.services;

import net.chriswareham.giftandgo.model.TransportRequest;

/**
 * This interface describes a service for recording transport requests.
 */
public interface TransportRequestService {
    /**
     * Save a transport request.
     *
     * @param transportRequest the transport request to save
     */
    void save(TransportRequest transportRequest);
}
