package com.eventora.platform.u20211c201;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Bootstrap class for the Eventora Ticketing Platform application.
 *
 * <p>Initializes Spring Boot auto-configuration and JPA auditing infrastructure.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@EnableJpaAuditing
@SpringBootApplication
public class Eb16692u20211c201pruebaApplication {

    /**
     * Application entry point.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(Eb16692u20211c201pruebaApplication.class, args);
    }

}