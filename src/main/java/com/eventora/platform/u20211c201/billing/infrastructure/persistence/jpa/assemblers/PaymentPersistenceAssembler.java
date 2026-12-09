package com.eventora.platform.u20211c201.billing.infrastructure.persistence.jpa.assemblers;

import com.eventora.platform.u20211c201.billing.domain.model.aggregates.Payment;
import com.eventora.platform.u20211c201.billing.infrastructure.persistence.jpa.entities.PaymentPersistenceEntity;

/**
 * Static assembler between payment domain and persistence representations.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public final class PaymentPersistenceAssembler {

    private PaymentPersistenceAssembler() {
    }

    /**
     * Converts a persistence entity to the payment aggregate.
     *
     * @param entity the {@link PaymentPersistenceEntity} to convert
     * @return the reconstituted {@link Payment}, or {@code null} when the entity is null
     */
    public static Payment toDomainFromPersistence(PaymentPersistenceEntity entity) {
        if (entity == null) return null;
        return Payment.reconstitute(
                entity.getId(),
                entity.getTicketId(),
                entity.getAmount(),
                entity.getCardHash(),
                entity.getPaidAt());
    }

    /**
     * Converts the payment aggregate to a persistence entity.
     *
     * @param payment the {@link Payment} to convert
     * @return the {@link PaymentPersistenceEntity}, or {@code null} when the payment is null
     */
    public static PaymentPersistenceEntity toPersistenceFromDomain(Payment payment) {
        if (payment == null) return null;
        var entity = new PaymentPersistenceEntity();
        // Only set ID if the payment already exists; for new payments JPA generates it
        if (payment.getId() != null) {
            entity.setId(payment.getId());
        }
        entity.setTicketId(payment.getTicketId());
        entity.setAmount(payment.getAmount());
        entity.setCardHash(payment.getCardHash());
        entity.setPaidAt(payment.getPaidAt());
        return entity;
    }
}
