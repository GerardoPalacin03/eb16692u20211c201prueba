package com.eventora.platform.u20211c201.ticketing.infrastructure.persistence.jpa.repositories;

import com.eventora.platform.u20211c201.ticketing.infrastructure.persistence.jpa.entities.TicketPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for ticket persistence entities.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Repository
public interface TicketPersistenceRepository extends JpaRepository<TicketPersistenceEntity, Long> {
}
