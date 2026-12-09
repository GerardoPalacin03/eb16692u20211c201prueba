package com.eventora.platform.u20211c201.ticketing.application.internal.queryservices;

import com.eventora.platform.u20211c201.ticketing.application.queryservices.TicketQueryService;
import com.eventora.platform.u20211c201.ticketing.domain.model.aggregates.Ticket;
import com.eventora.platform.u20211c201.ticketing.domain.model.queries.GetTicketByIdQuery;
import com.eventora.platform.u20211c201.ticketing.domain.repositories.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Application service that resolves ticket read queries.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
public class TicketQueryServiceImpl implements TicketQueryService {
    private final TicketRepository ticketRepository;

    /**
     * Constructor.
     *
     * @param ticketRepository the {@link TicketRepository} instance
     */
    public TicketQueryServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public Optional<Ticket> handle(GetTicketByIdQuery query) {
        return ticketRepository.findById(query.ticketId());
    }
}
