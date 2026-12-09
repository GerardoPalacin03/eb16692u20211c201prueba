package com.eventora.platform.u20211c201.ticketing.infrastructure.persistence.jpa.assemblers;

import com.eventora.platform.u20211c201.ticketing.domain.model.aggregates.Ticket;
import com.eventora.platform.u20211c201.ticketing.infrastructure.persistence.jpa.entities.TicketPersistenceEntity;

/**
 * Static assembler between ticket domain and persistence representations.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public final class TicketPersistenceAssembler {

    private TicketPersistenceAssembler() {
    }

    /**
     * Converts a persistence entity to the ticket aggregate.
     *
     * @param entity the {@link TicketPersistenceEntity} to convert
     * @return the reconstituted {@link Ticket}, or {@code null} when the entity is null
     */
    public static Ticket toDomainFromPersistence(TicketPersistenceEntity entity) {
        if (entity == null) return null;
        return Ticket.reconstitute(
                entity.getId(),
                entity.getEventId(),
                entity.getBuyerName(),
                entity.getBuyerEmail(),
                entity.getPrice(),
                entity.getPurchasedAt());
    }

    /**
     * Converts the ticket aggregate to a persistence entity.
     *
     * @param ticket the {@link Ticket} to convert
     * @return the {@link TicketPersistenceEntity}, or {@code null} when the ticket is null
     */
    public static TicketPersistenceEntity toPersistenceFromDomain(Ticket ticket) {
        if (ticket == null) return null;
        var entity = new TicketPersistenceEntity();
        // Only set ID if the ticket already exists; for new tickets JPA generates it
        if (ticket.getId() != null) {
            entity.setId(ticket.getId());
        }
        entity.setEventId(ticket.getEventId());
        entity.setBuyerName(ticket.getBuyerName());
        entity.setBuyerEmail(ticket.getBuyerEmail());
        entity.setPrice(ticket.getPrice());
        entity.setPurchasedAt(ticket.getPurchasedAt());
        return entity;
    }
}
