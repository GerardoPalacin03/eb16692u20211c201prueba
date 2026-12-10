package com.eventora.platform.u20211c201.ticketing.interfaces.acl;

import java.util.UUID;

/**
 * Published language of the ticketing context: the minimum ticket data that other bounded contexts
 * are allowed to know. It hides the internal {@code Ticket} aggregate.
 *
 * @param ticketId the ticket identifier
 * @param eventId  the event the ticket was sold for
 * @param price    the price paid for the ticket
 * @author Palacin Lazo Gerardo Valentin
 */
public record TicketSummary(Long ticketId, UUID eventId, Double price) {
}
