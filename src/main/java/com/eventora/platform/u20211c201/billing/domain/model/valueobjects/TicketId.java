package com.eventora.platform.u20211c201.billing.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

/**
 * Value object representing the identifier of a ticket.
 *
 * <p>The ticket belongs to the ticketing context, so a payment references it only by identity.</p>
 *
 * @param value the ticket identifier. Cannot be null or less than 1.
 * @author Palacin Lazo Gerardo Valentin
 */
@NullMarked
public record TicketId(Long value) {

    /**
     * Compact constructor for {@link TicketId}.
     *
     * @param value the ticket identifier.
     * @throws IllegalArgumentException if the value is null or less than 1.
     */
    public TicketId {
        if (value == null || value < 1) {
            throw new IllegalArgumentException("Ticket id cannot be null or less than 1");
        }
    }
}
