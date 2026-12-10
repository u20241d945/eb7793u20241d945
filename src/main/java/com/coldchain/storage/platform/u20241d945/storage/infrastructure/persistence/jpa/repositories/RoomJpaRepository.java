package com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.repositories;


import com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.entities.RoomPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/** Provides Spring Data access to product rows. */
public interface RoomJpaRepository extends JpaRepository<RoomPersistenceEntity, Long> {
    List<RoomPersistenceEntity> findAllByOrderByIdAsc();

    Optional<RoomPersistenceEntity> findByCode(String code);

    boolean existsByCode(String code);
}
