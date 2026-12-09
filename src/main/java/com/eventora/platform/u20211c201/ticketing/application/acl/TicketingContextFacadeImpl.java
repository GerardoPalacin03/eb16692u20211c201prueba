package com.eventora.platform.u20211c201.ticketing.application.acl;

import com.eventora.platform.u20211c201.ticketing.application.queryservices.TicketQueryService;
import com.eventora.platform.u20211c201.ticketing.domain.model.queries.GetTicketByIdQuery;
import com.eventora.platform.u20211c201.ticketing.interfaces.acl.TicketSummary;
import com.eventora.platform.u20211c201.ticketing.interfaces.acl.TicketingContextFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Application-layer implementation of the Ticketing ACL facade.
 *
 * <p>Provides a simplified integration surface for other bounded contexts without coupling them
 * to the Ticketing internal model.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
public class TicketingContextFacadeImpl implements TicketingContextFacade {
    private final TicketQueryService ticketQueryService;

    /**
     * Constructor.
     *
     * @param ticketQueryService the {@link TicketQueryService} instance
     */
    public TicketingContextFacadeImpl(TicketQueryService ticketQueryService) {
        this.ticketQueryService = ticketQueryService;
    }

    @Override
    public Optional<TicketSummary> fetchTicketById(Long ticketId) {
        if (ticketId == null || ticketId < 1) {
            return Optional.empty();
        }
        return ticketQueryService.handle(new GetTicketByIdQuery(ticketId))
                .map(ticket -> new TicketSummary(ticket.getId(), ticket.getEventId().value(), ticket.getPrice()));
    }
}
