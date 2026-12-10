package com.eventora.platform.u20211c201.billing.infrastructure.persistence.jpa.entities;

import com.eventora.platform.u20211c201.billing.domain.model.valueobjects.TicketId;
import com.eventora.platform.u20211c201.billing.infrastructure.persistence.jpa.converters.TicketIdPersistenceConverter;
import com.eventora.platform.u20211c201.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for payments.
 *
 * <p>The {@code ticket_id} column is unique, so the database also guarantees that a ticket has
 * at most one payment.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
public class PaymentPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = TicketIdPersistenceConverter.class)
    @Column(name = "ticket_id", nullable = false, unique = true)
    private TicketId ticketId;

    @Column(name = "amount", nullable = false)
    private Double amount;

    @Column(name = "card_hash", nullable = false, length = 100)
    private String cardHash;

    @Column(name = "paid_at", nullable = false)
    private LocalDateTime paidAt;
}
