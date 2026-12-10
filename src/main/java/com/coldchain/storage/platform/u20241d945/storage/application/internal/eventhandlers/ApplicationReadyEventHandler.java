package com.coldchain.storage.platform.u20241d945.storage.application.internal.eventhandlers;


import com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241d945.storage.domain.model.valueobjects.RoomCode;
import com.coldchain.storage.platform.u20241d945.storage.domain.repositories.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/** Seeds the catalog with rooms used in the walkthrough. */
@Component
@RequiredArgsConstructor
public class ApplicationReadyEventHandler {
    private final RoomRepository rooms;

    /** Inserts the sample rooms whose codes are absent. */
    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void seedRooms() {
        insertIfMissing(new RoomCode("CC-420001"), "LIM01", 12000,"kg");
        insertIfMissing(new RoomCode("CC-420002"), "LIM02", 85,"ton");
        insertIfMissing(new RoomCode("CC-420003"), "LIM03", 0,"kg");
        insertIfMissing(new RoomCode("CC-420004"), "LIM04", 6450,"kg");

    }

    private void insertIfMissing(RoomCode code, String location,int amount, String unit) {
        if (!rooms.existsByCode(code)) {
            rooms.insert(new ColdRoom(null, code, location, amount,unit));
        }
    }
}
