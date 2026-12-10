package com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.transform;


import com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.resources.RoomResource;

/** Maps a room to the fields exposed by the storage API. */
public final class RoomResourceFromAggregateAssembler {
    private RoomResourceFromAggregateAssembler() {
    }

    public static RoomResource toResource(ColdRoom room) {
        return new RoomResource(room.getId(), room.getCode().value(), room.getLocation(),
                room.getAmount(),room.getUnit());
    }
}
