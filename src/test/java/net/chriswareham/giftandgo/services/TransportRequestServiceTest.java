package net.chriswareham.giftandgo.services;

import java.time.LocalDateTime;

import net.chriswareham.giftandgo.model.TransportRequest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.JdbcTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;

@JdbcTest
@Sql({"/schema.sql"})
public class TransportRequestServiceTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private TransportRequestService service;

    @BeforeEach
    public void createService() {
        service = new TransportRequestServiceImpl(jdbcTemplate);
    }

    @Test
    void saveValid() {
        service.save(new TransportRequest("uri", 200, "127.0.0.1", "ZZ", "Acme ISP", 1L, LocalDateTime.now()));
    }
}
