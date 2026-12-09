package com.eventora.platform.u20211c201.ticketing.application.internal.commandservices;

import com.eventora.platform.u20211c201.shared.application.result.ApplicationError;
import com.eventora.platform.u20211c201.shared.application.result.Result;
import com.eventora.platform.u20211c201.shared.domain.model.valueobjects.EmailAddress;
import com.eventora.platform.u20211c201.ticketing.application.commandservices.TicketCommandService;
import com.eventora.platform.u20211c201.ticketing.domain.model.aggregates.Ticket;
import com.eventora.platform.u20211c201.ticketing.domain.model.commands.CreateTicketCommand;
import com.eventora.platform.u20211c201.ticketing.domain.model.commands.SeedTicketsCommand;
import com.eventora.platform.u20211c201.ticketing.domain.model.valueobjects.EventId;
import com.eventora.platform.u20211c201.ticketing.domain.repositories.TicketRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Application service that executes ticket commands.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
public class TicketCommandServiceImpl implements TicketCommandService {
    private final TicketRepository ticketRepository;

    /**
     * Constructor.
     *
     * @param ticketRepository the {@link TicketRepository} instance
     */
    public TicketCommandServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public Result<Long, ApplicationError> handle(CreateTicketCommand command) {
        var ticket = new Ticket(command);
        try {
            ticket = ticketRepository.save(ticket);
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("create-ticket", e.getMessage()));
        }
        return Result.success(ticket.getId());
    }

    @Override
    public void handle(SeedTicketsCommand command) {
        if (ticketRepository.count() > 0) {
            return;
        }
        var conferenceEventId = EventId.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6");
        var workshopEventId = EventId.fromString("4ba93f64-8123-4582-b3fc-9b333a67bcf7");
        var seedTickets = List.of(
                new Ticket(
                        new CreateTicketCommand(conferenceEventId, "Juan Pérez", new EmailAddress("juan.perez@email.com"), 30.00),
                        LocalDateTime.of(2025, 7, 1, 10, 45, 0)),
                new Ticket(
                        new CreateTicketCommand(conferenceEventId, "María Torres", new EmailAddress("maria.torres@email.com"), 30.00),
                        LocalDateTime.of(2025, 7, 1, 11, 10, 0)),
                new Ticket(
                        new CreateTicketCommand(workshopEventId, "Carlos Sánchez", new EmailAddress("carlos.sanchez@email.com"), 60.00),
                        LocalDateTime.of(2025, 7, 1, 12, 30, 0)));
        seedTickets.forEach(ticketRepository::save);
    }
}
