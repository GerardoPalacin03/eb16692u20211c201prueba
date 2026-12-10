package com.eventora.platform.u20211c201.ticketing.infrastructure.persistence.jpa.adapters;

import com.eventora.platform.u20211c201.shared.infrastructure.events.DomainEventPublisher;
import com.eventora.platform.u20211c201.ticketing.domain.model.aggregates.Ticket;
import com.eventora.platform.u20211c201.ticketing.domain.repositories.TicketRepository;
import com.eventora.platform.u20211c201.ticketing.infrastructure.persistence.jpa.assemblers.TicketPersistenceAssembler;
import com.eventora.platform.u20211c201.ticketing.infrastructure.persistence.jpa.repositories.TicketPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository adapter that bridges the ticket domain repository port with Spring Data JPA.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Repository
public class TicketRepositoryImpl implements TicketRepository {

    private final TicketPersistenceRepository ticketPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    /**
     * Constructor.
     *
     * @param ticketPersistenceRepository the Spring Data repository
     * @param domainEventPublisher        the shared domain event publisher
     */
    public TicketRepositoryImpl(
            TicketPersistenceRepository ticketPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.ticketPersistenceRepository = ticketPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<Ticket> findById(Long id) {
        return ticketPersistenceRepository.findById(id).map(TicketPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public Ticket save(Ticket ticket) {
        var saved = ticketPersistenceRepository.save(TicketPersistenceAssembler.toPersistenceFromDomain(ticket));
        var savedTicket = TicketPersistenceAssembler.toDomainFromPersistence(saved);
        domainEventPublisher.publishAndClearEvents(ticket);
        return savedTicket;
    }

    @Override
    public long count() {
        return ticketPersistenceRepository.count();
    }
}
