package com.eventora.platform.u20211c201.billing.domain.repositories;

import com.eventora.platform.u20211c201.billing.domain.model.aggregates.Payment;
import com.eventora.platform.u20211c201.billing.domain.model.valueobjects.TicketId;

import java.util.Optional;

/**
 * Billing payment repository port.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface PaymentRepository {
    /**
     * Finds a payment by its identifier.
     *
     * @param id the payment id
     * @return the payment, if found
     */
    Optional<Payment> findById(Long id);

    /**
     * Saves a payment.
     *
     * @param payment the payment to save
     * @return the saved payment with its generated id
     */
    Payment save(Payment payment);

    /**
     * Checks whether a ticket already has a payment.
     *
     * @param ticketId the ticket id
     * @return true if a payment exists for the ticket, false otherwise
     */
    boolean existsByTicketId(TicketId ticketId);
}
