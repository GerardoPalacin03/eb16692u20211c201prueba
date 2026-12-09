package com.eventora.platform.u20211c201.billing.domain.model.commands;

import com.eventora.platform.u20211c201.billing.domain.model.valueobjects.TicketId;

/**
 * Command to create a payment.
 *
 * <p>It carries the raw card number only until the application service hashes it. The
 * {@link #toString()} method masks the card number so it can never reach a log.</p>
 *
 * @param ticketId   the ticket being paid. Cannot be null.
 * @param amount     the amount paid. Cannot be null and must be greater than zero.
 * @param cardNumber the raw card number. Cannot be null or blank.
 * @author Palacin Lazo Gerardo Valentin
 */
public record CreatePaymentCommand(TicketId ticketId, Double amount, String cardNumber) {

    /**
     * Compact constructor for {@link CreatePaymentCommand}.
     *
     * @throws IllegalArgumentException if any value is missing or the amount is not positive.
     */
    public CreatePaymentCommand {
        if (ticketId == null) {
            throw new IllegalArgumentException("Ticket id cannot be null");
        }
        if (amount == null || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (cardNumber == null || cardNumber.isBlank()) {
            throw new IllegalArgumentException("Card number cannot be null or blank");
        }
    }

    /**
     * Returns a representation of the command that hides the card number.
     *
     * @return the masked text representation
     */
    @Override
    public String toString() {
        return "CreatePaymentCommand[ticketId=%s, amount=%s, cardNumber=****]".formatted(ticketId, amount);
    }
}
