package net.chriswareham.giftandgo.services;

import java.util.List;

import net.chriswareham.giftandgo.model.TransportRequestRecord;

/**
 * This interface describes a service for parsing transport files.
 */
public interface TransportParserService {
    /**
     * Parse a transport file.
     *
     * @param file the file to parse
     * @param lenient whether to ignore invalid records
     * @return the transport records parsed from the file
     * @throws TransportParserException if errors are encountered parsing the file
     */
    List<TransportRequestRecord> parse(String file, boolean lenient) throws TransportParserException;
}
