package com.coldchain.storage.platform.u20241d945.storage.domain.repositories;

import com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241d945.storage.domain.model.valueobjects.RoomCode;

import java.util.List;
import java.util.Optional;

/** Defines how storage use cases store and retrieve rooms. */
public interface RoomRepository {
    List<ColdRoom> findAllByIdAscending();

    Optional<ColdRoom> findByCode(RoomCode code);

    boolean existsByCode(RoomCode code);

    void insert(ColdRoom coldRoom);

    void updatePreferredQuantity(ColdRoom coldRoom);
}
