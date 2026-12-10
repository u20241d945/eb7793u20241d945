package com.coldchain.storage.platform.u20241d945.storage.application.internal.queryservices;


import com.coldchain.storage.platform.u20241d945.storage.application.queries.GetAllRoomsQuery;
import com.coldchain.storage.platform.u20241d945.storage.application.queryservices.RoomQueryService;
import com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241d945.storage.domain.repositories.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Retrieves the rooms for the collection query. */
@Service
@RequiredArgsConstructor
public class ProductQueryServiceImpl implements RoomQueryService {
    private final RoomRepository rooms;

    @Override
    @Transactional(readOnly = true)
    public List<ColdRoom> handle(GetAllRoomsQuery query) {
        return rooms.findAllByIdAscending();
    }
}
