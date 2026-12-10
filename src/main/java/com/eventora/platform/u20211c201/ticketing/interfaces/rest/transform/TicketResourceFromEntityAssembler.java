package com.eventora.platform.u20211c201.ticketing.interfaces.rest.transform;

import com.eventora.platform.u20211c201.ticketing.domain.model.aggregates.Ticket;
import com.eventora.platform.u20211c201.ticketing.interfaces.rest.resources.TicketResource;

import java.time.format.DateTimeFormatter;

/**
 * Assembler to convert a {@link Ticket} to a {@link TicketResource}.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public class TicketResourceFromEntityAssembler {
    /**
     * Converts a Ticket to a TicketResource.
     *
     * @param entity the {@link Ticket} to convert
     * @return the {@link TicketResource} that results from the conversion
     */
    public static TicketResource toResourceFromEntity(Ticket entity) {
        return new TicketResource(
                entity.getId(),
                entity.getEventId().value().toString(),
                entity.getBuyerName(),
                entity.getBuyerEmail().address(),
                entity.getPrice(),
                entity.getPurchasedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
    }
}
