package net.chriswareham.giftandgo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * This class provides an entry point for the transport application.
 */
@SpringBootApplication
public class TransportApplication {
    /**
     * Run the transport application.
     *
     * @param args the command line arguments
     */
    public static void main(final String... args) {
        SpringApplication.run(TransportApplication.class, args);
    }
}
