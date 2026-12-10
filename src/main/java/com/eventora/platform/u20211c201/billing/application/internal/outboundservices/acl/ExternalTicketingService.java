package com.eventora.platform.u20211c201.billing.application.internal.outboundservices.acl;

import com.eventora.platform.u20211c201.billing.domain.model.valueobjects.TicketId;
import com.eventora.platform.u20211c201.ticketing.interfaces.acl.TicketSummary;
import com.eventora.platform.u20211c201.ticketing.interfaces.acl.TicketingContextFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * ACL service used by the Billing bounded context to interact with Ticketing capabilities.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
public class ExternalTicketingService {
    private final TicketingContextFacade ticketingContextFacade;

    /**
     * Creates the service with the Ticketing ACL facade dependency.
     *
     * @param ticketingContextFacade ticketing bounded-context facade
     */
    public ExternalTicketingService(TicketingContextFacade ticketingContextFacade) {
        this.ticketingContextFacade = ticketingContextFacade;
    }

    /**
     * Fetches the price of a ticket. An empty result means that the ticket does not exist.
     *
     * @param ticketId the ticket identifier
     * @return the ticket price, or an empty optional when the ticket does not exist
     */
    public Optional<Double> fetchTicketPriceById(TicketId ticketId) {
        return ticketingContextFacade.fetchTicketById(ticketId.value()).map(TicketSummary::price);
    }
}
