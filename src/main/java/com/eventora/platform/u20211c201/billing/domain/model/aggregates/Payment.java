package com.eventora.platform.u20211c201.billing.domain.model.aggregates;

import com.eventora.platform.u20211c201.billing.domain.model.valueobjects.TicketId;
import com.eventora.platform.u20211c201.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * Payment aggregate root.
 *
 * <p>Represents the payment of one ticket. It stores only the hash of the card number, never the
 * card number itself. The payment date is generated when the payment is created.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Getter
public class Payment extends AbstractDomainAggregateRoot<Payment> {
    /**
     * The unique identifier of the payment.
     */
    private Long id;

    /**
     * The ticket that was paid.
     */
    private TicketId ticketId;

    /**
     * The amount paid.
     */
    private Double amount;

    /**
     * The one-way hash of the card number used to pay.
     */
    private String cardHash;

    /**
     * The date and time of the payment.
     */
    private LocalDateTime paidAt;

    /**
     * Protected default constructor used by {@link #reconstitute}.
     */
    protected Payment() {
    }

    /**
     * Creates a new payment made right now.
     *
     * @param ticketId the ticket being paid.
     * @param amount   the amount paid.
     * @param cardHash the hash of the card number. Cannot be null or blank.
     * @throws IllegalArgumentException if the card hash is null or blank.
     */
    public Payment(TicketId ticketId, Double amount, String cardHash) {
        if (cardHash == null || cardHash.isBlank()) {
            throw new IllegalArgumentException("Card hash cannot be null or blank");
        }
        this.ticketId = ticketId;
        this.amount = amount;
        this.cardHash = cardHash;
        this.paidAt = LocalDateTime.now();
    }

    /**
     * Reconstitutes an existing payment from persistence state.
     *
     * @param id       the unique identifier.
     * @param ticketId the ticket id.
     * @param amount   the amount paid.
     * @param cardHash the card hash.
     * @param paidAt   the payment date and time.
     * @return the reconstituted {@link Payment} instance.
     */
    public static Payment reconstitute(Long id, TicketId ticketId, Double amount, String cardHash, LocalDateTime paidAt) {
        var payment = new Payment();
        payment.id = id;
        payment.ticketId = ticketId;
        payment.amount = amount;
        payment.cardHash = cardHash;
        payment.paidAt = paidAt;
        return payment;
    }
}
