package net.chriswareham.giftandgo.services;

import net.chriswareham.giftandgo.model.TransportRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * This interface describes a service for recording transport requests.
 *
 * <p>This would normally delegate persistence to a data access class, for
 * brevity this functionality has been included here instead. The data access
 * class would use an ORM framework such as jOOQ or Spring Data JPA, instead of
 * the JDBC template used here. Caching for read operations would be annotated
 * on the methods of the data access class, while transaction boundaries would
 * be annotated in this service.</p>
 */
@Service
public class TransportRequestServiceImpl implements TransportRequestService {
    /**
     * The insert statement.
     */
    private static final String INSERT_STATEMENT = "INSERT INTO request (id, uri, status_code, ip_address, country_code, provider, duration, created) VALUES (DEFAULT, ?, ?, ?, ?, ?, ?, ?)";

    /**
     * The JDBC template.
     */
    private final JdbcTemplate jdbcTemplate;

    /**
     * Construct an instance of a service for recording transport requests.
     *
     * @param jdbcTemplate the JDBC template
     */
    @Autowired
    public TransportRequestServiceImpl(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void save(final TransportRequest transportRequest) {
        jdbcTemplate.update(INSERT_STATEMENT,
            transportRequest.uri(),
            transportRequest.statusCode(),
            transportRequest.ipAddress(),
            transportRequest.countryCode(),
            transportRequest.provider(),
            transportRequest.duration(),
            transportRequest.created());
    }
}
