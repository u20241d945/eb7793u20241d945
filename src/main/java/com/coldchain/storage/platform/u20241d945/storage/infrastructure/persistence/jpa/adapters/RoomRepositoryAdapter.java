package com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.adapters;


import com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241d945.storage.domain.model.valueobjects.RoomCode;
import com.coldchain.storage.platform.u20241d945.storage.domain.repositories.RoomRepository;
import com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.assemblers.RoomPersistenceAssembler;
import com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.repositories.RoomJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/** Implements the storage repository port and maps its JPA results. */
@Repository
@RequiredArgsConstructor
public class RoomRepositoryAdapter implements RoomRepository {
    private final RoomJpaRepository rooms;

    @Override
    public List<ColdRoom> findAllByIdAscending() {
        return rooms.findAllByOrderByIdAsc().stream()
                .map(RoomPersistenceAssembler::toDomain)
                .toList();
    }

    @Override
    public Optional<ColdRoom> findByCode(RoomCode code) {
        return rooms.findByCode(code.value()).map(RoomPersistenceAssembler::toDomain);
    }

    @Override
    public boolean existsByCode(RoomCode code) {
        return rooms.existsByCode(code.value());
    }

    @Override
    public void insert(ColdRoom room) {
        rooms.save(RoomPersistenceAssembler.newEntity(room));
    }

    @Override
    public void updatePreferredQuantity(ColdRoom room) {
        var entity = rooms.findById(room.getId()).orElseThrow();
        entity.setAmount(room.getAmount());
    }
}
