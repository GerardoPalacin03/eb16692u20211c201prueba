package com.eventora.platform.u20211c201.ticketing.domain.repositories;

import com.eventora.platform.u20211c201.ticketing.domain.model.aggregates.Ticket;

import java.util.Optional;

/**
 * Ticketing ticket repository port.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface TicketRepository {
    /**
     * Finds a ticket by its identifier.
     *
     * @param id the ticket id
     * @return the ticket, if found
     */
    Optional<Ticket> findById(Long id);

    /**
     * Saves a ticket.
     *
     * @param ticket the ticket to save
     * @return the saved ticket with its generated id
     */
    Ticket save(Ticket ticket);

    /**
     * Counts the stored tickets.
     *
     * @return the number of tickets
     */
    long count();
}
