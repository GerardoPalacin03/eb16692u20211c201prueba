package com.eventora.platform.u20211c201.ticketing.infrastructure.persistence.jpa.entities;

import com.eventora.platform.u20211c201.shared.domain.model.valueobjects.EmailAddress;
import com.eventora.platform.u20211c201.shared.infrastructure.persistence.jpa.converters.EmailAddressPersistenceConverter;
import com.eventora.platform.u20211c201.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.eventora.platform.u20211c201.ticketing.domain.model.valueobjects.EventId;
import com.eventora.platform.u20211c201.ticketing.infrastructure.persistence.jpa.converters.EventIdPersistenceConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for tickets.
 *
 * <p>The audit columns {@code created_at} and {@code updated_at} are inherited from
 * {@link AuditableAbstractPersistenceEntity}.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Entity
@Table(name = "tickets")
@Getter
@Setter
@NoArgsConstructor
public class TicketPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = EventIdPersistenceConverter.class)
    @Column(name = "event_id", nullable = false, length = 36)
    private EventId eventId;

    @Column(name = "buyer_name", nullable = false)
    private String buyerName;

    @Convert(converter = EmailAddressPersistenceConverter.class)
    @Column(name = "buyer_email", nullable = false)
    private EmailAddress buyerEmail;

    @Column(name = "price", nullable = false)
    private Double price;

    @Column(name = "purchased_at", nullable = false)
    private LocalDateTime purchasedAt;
}
