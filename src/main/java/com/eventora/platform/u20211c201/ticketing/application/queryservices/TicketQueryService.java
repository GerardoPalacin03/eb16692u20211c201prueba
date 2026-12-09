package com.eventora.platform.u20211c201.ticketing.application.queryservices;

import com.eventora.platform.u20211c201.ticketing.domain.model.aggregates.Ticket;
import com.eventora.platform.u20211c201.ticketing.domain.model.queries.GetTicketByIdQuery;

import java.util.Optional;

/**
 * Application service contract for ticket read queries.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface TicketQueryService {
    /**
     * Handles retrieval of a ticket by id.
     *
     * @param query ticket-id query
     * @return matching ticket, if found
     * @see GetTicketByIdQuery
     */
    Optional<Ticket> handle(GetTicketByIdQuery query);
}
