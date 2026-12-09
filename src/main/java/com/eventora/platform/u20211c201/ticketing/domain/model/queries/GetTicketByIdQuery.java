package com.eventora.platform.u20211c201.ticketing.domain.model.queries;

/**
 * Query to get a ticket by id.
 *
 * @param ticketId the id of the ticket to retrieve. Cannot be null or less than 1.
 * @author Palacin Lazo Gerardo Valentin
 */
public record GetTicketByIdQuery(Long ticketId) {

    /**
     * Compact constructor for {@link GetTicketByIdQuery}.
     *
     * @throws IllegalArgumentException if the ticket id is null or less than 1.
     */
    public GetTicketByIdQuery {
        if (ticketId == null || ticketId <= 0) {
            throw new IllegalArgumentException("Ticket id is required");
        }
    }
}
