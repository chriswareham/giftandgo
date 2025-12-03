package net.chriswareham.giftandgo.services;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

import net.chriswareham.giftandgo.model.TransportRequestRecord;
import net.chriswareham.giftandgo.util.CsvReader;
import net.chriswareham.giftandgo.util.DoubleUtils;

import org.springframework.stereotype.Service;

/**
 * This class implements a service for parsing transport files.
 */
@Service
public class TransportParserServiceImpl implements TransportParserService {
    /**
     * {@inheritDoc}
     */
    @Override
    public List<TransportRequestRecord> parse(final String file, final boolean lenient) throws TransportParserException {
        List<TransportRequestRecord> requestRecords = new ArrayList<>();

        try (CsvReader reader = new CsvReader(new StringReader(file), '|')) {
            int line = 1;
            for (List<String> fields = reader.parseLine(); fields != null; fields = reader.parseLine(fields), ++line) {
                if (fields.size() == 7) {
                    requestRecords.add(new TransportRequestRecord(
                        fields.get(0),
                        fields.get(1),
                        fields.get(2),
                        fields.get(3),
                        fields.get(4),
                        DoubleUtils.parse(fields.get(5), 0.0),
                        DoubleUtils.parse(fields.get(6), 0.0))
                    );
                } else if (!lenient) {
                    throw new TransportParserException("Invalid record at line " + line + ", insufficient fields");
                }
            }
        } catch (IOException exception) {
            throw new TransportParserException("Unexpected error parsing file", exception);
        }

        return requestRecords;
    }
}
