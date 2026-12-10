package com.eventora.platform.u20211c201.billing.infrastructure.persistence.jpa.repositories;

import com.eventora.platform.u20211c201.billing.domain.model.valueobjects.TicketId;
import com.eventora.platform.u20211c201.billing.infrastructure.persistence.jpa.entities.PaymentPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for payment persistence entities.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Repository
public interface PaymentPersistenceRepository extends JpaRepository<PaymentPersistenceEntity, Long> {

    /**
     * Counts the payments of a ticket.
     *
     * @param ticketId the ticket id
     * @return the number of payments found for the ticket
     */
    @Query("select count(payment) from PaymentPersistenceEntity payment where payment.ticketId = :ticketId")
    long countByTicketId(@Param("ticketId") TicketId ticketId);
}
