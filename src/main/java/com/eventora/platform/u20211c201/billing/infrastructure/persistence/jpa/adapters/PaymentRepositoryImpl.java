package com.eventora.platform.u20211c201.billing.infrastructure.persistence.jpa.adapters;

import com.eventora.platform.u20211c201.billing.domain.model.aggregates.Payment;
import com.eventora.platform.u20211c201.billing.domain.model.valueobjects.TicketId;
import com.eventora.platform.u20211c201.billing.domain.repositories.PaymentRepository;
import com.eventora.platform.u20211c201.billing.infrastructure.persistence.jpa.assemblers.PaymentPersistenceAssembler;
import com.eventora.platform.u20211c201.billing.infrastructure.persistence.jpa.repositories.PaymentPersistenceRepository;
import com.eventora.platform.u20211c201.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository adapter that bridges the payment domain repository port with Spring Data JPA.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Repository
public class PaymentRepositoryImpl implements PaymentRepository {

    private final PaymentPersistenceRepository paymentPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    /**
     * Constructor.
     *
     * @param paymentPersistenceRepository the Spring Data repository
     * @param domainEventPublisher         the shared domain event publisher
     */
    public PaymentRepositoryImpl(
            PaymentPersistenceRepository paymentPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.paymentPersistenceRepository = paymentPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<Payment> findById(Long id) {
        return paymentPersistenceRepository.findById(id).map(PaymentPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public Payment save(Payment payment) {
        var saved = paymentPersistenceRepository.save(PaymentPersistenceAssembler.toPersistenceFromDomain(payment));
        var savedPayment = PaymentPersistenceAssembler.toDomainFromPersistence(saved);
        domainEventPublisher.publishAndClearEvents(payment);
        return savedPayment;
    }

    @Override
    public boolean existsByTicketId(TicketId ticketId) {
        return paymentPersistenceRepository.countByTicketId(ticketId) > 0;
    }
}
