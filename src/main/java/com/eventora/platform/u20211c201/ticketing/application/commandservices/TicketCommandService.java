package com.eventora.platform.u20211c201.ticketing.application.commandservices;

import com.eventora.platform.u20211c201.shared.application.result.ApplicationError;
import com.eventora.platform.u20211c201.shared.application.result.Result;
import com.eventora.platform.u20211c201.ticketing.domain.model.commands.CreateTicketCommand;
import com.eventora.platform.u20211c201.ticketing.domain.model.commands.SeedTicketsCommand;

/**
 * Application service contract for commands over the Ticket aggregate.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface TicketCommandService {
    /**
     * Handles ticket creation.
     *
     * @param command command containing the ticket data
     * @return created ticket identifier or an application error
     * @see CreateTicketCommand
     */
    Result<Long, ApplicationError> handle(CreateTicketCommand command);

    /**
     * Handles the seeding of the initial tickets. It does nothing when tickets already exist.
     *
     * @param command the seed command
     * @see SeedTicketsCommand
     */
    void handle(SeedTicketsCommand command);
}
