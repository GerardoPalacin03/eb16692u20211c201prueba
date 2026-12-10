package com.eventora.platform.u20211c201.ticketing.interfaces.acl;

import java.util.Optional;

/**
 * ACL facade that exposes Ticketing bounded context capabilities to other contexts.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface TicketingContextFacade {
    /**
     * Fetches the summary of a ticket, which also tells whether the ticket exists.
     *
     * @param ticketId the ticket identifier
     * @return the ticket summary, or an empty optional when the ticket does not exist
     */
    Optional<TicketSummary> fetchTicketById(Long ticketId);
}
