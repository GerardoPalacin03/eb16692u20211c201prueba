package com.eventora.platform.u20211c201.ticketing.application.internal.eventhandlers;

import com.eventora.platform.u20211c201.ticketing.application.commandservices.TicketCommandService;
import com.eventora.platform.u20211c201.ticketing.domain.model.commands.SeedTicketsCommand;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

/**
 * Application lifecycle handler that ensures the initial tickets are seeded when the application is ready.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
@Slf4j
public class ApplicationReadyEventHandler {
    private final TicketCommandService ticketCommandService;

    /**
     * Constructor.
     *
     * @param ticketCommandService the {@link TicketCommandService} instance
     */
    public ApplicationReadyEventHandler(TicketCommandService ticketCommandService) {
        this.ticketCommandService = ticketCommandService;
    }

    /**
     * Handles the Spring application-ready event and triggers the tickets seeding verification.
     *
     * @param event Spring Boot readiness event
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        log.info("Starting to verify if tickets seeding is needed for {} at {}", applicationName, currentTimestamp());
        ticketCommandService.handle(new SeedTicketsCommand());
        log.info("Tickets seeding verification finished for {} at {}", applicationName, currentTimestamp());
    }

    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
