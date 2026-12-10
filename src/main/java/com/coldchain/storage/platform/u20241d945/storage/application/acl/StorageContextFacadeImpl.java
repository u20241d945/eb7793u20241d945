package com.coldchain.storage.platform.u20241d945.storage.application.acl;


import com.coldchain.storage.platform.u20241d945.storage.domain.model.valueobjects.RoomCode;
import com.coldchain.storage.platform.u20241d945.storage.domain.repositories.RoomRepository;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.acl.StorageContextFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Uses storage rules and persistence to check an external room code. */
@Service
@RequiredArgsConstructor
public class StorageContextFacadeImpl implements StorageContextFacade {
    private final RoomRepository rooms;

    @Override
    @Transactional(readOnly = true)
    public RoomLookup checkRoom(String code) {
        RoomCode roomCode;
        try {
            roomCode = new RoomCode(code);
        } catch (IllegalArgumentException invalidCode) {
            return RoomLookup.INVALID_CODE;
        }
        return rooms.existsByCode(roomCode) ? RoomLookup.FOUND : RoomLookup.NOT_FOUND;
    }


}
