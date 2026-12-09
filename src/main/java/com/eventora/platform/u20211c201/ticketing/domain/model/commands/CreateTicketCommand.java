package com.eventora.platform.u20211c201.ticketing.domain.model.commands;

import com.eventora.platform.u20211c201.shared.domain.model.valueobjects.EmailAddress;
import com.eventora.platform.u20211c201.ticketing.domain.model.valueobjects.EventId;

/**
 * Command to create a ticket.
 *
 * @param eventId    the event the ticket is sold for. Cannot be null.
 * @param buyerName  the name of the buyer. Cannot be null or blank.
 * @param buyerEmail the email of the buyer. Cannot be null.
 * @param price      the price paid for the ticket. Cannot be null and must be greater than zero.
 * @author Palacin Lazo Gerardo Valentin
 */
public record CreateTicketCommand(EventId eventId, String buyerName, EmailAddress buyerEmail, Double price) {

    /**
     * Compact constructor for {@link CreateTicketCommand}.
     *
     * @throws IllegalArgumentException if any of the values is missing or the price is not positive.
     */
    public CreateTicketCommand {
        if (eventId == null) {
            throw new IllegalArgumentException("Event id cannot be null");
        }
        if (buyerName == null || buyerName.isBlank()) {
            throw new IllegalArgumentException("Buyer name cannot be null or blank");
        }
        if (buyerEmail == null) {
            throw new IllegalArgumentException("Buyer email cannot be null");
        }
        if (price == null || price <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
    }
}
