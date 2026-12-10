package com.coldchain.storage.platform.u20241d945.storage.application.queryservices;

import com.coldchain.storage.platform.u20241d945.storage.application.queries.GetAllRoomsQuery;
import com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates.ColdRoom;

import java.util.List;

/** Defines the room read use case. */
public interface RoomQueryService {
    List<ColdRoom> handle(GetAllRoomsQuery query);
}
