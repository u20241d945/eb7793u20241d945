package com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.repositories;


import com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.entities.BookingPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/** Provides Spring Data access to operation rows. */
public interface BookingJpaRepository extends JpaRepository<BookingPersistenceEntity, Long> {
}
