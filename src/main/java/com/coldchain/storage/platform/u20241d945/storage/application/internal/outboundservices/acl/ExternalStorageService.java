package com.coldchain.storage.platform.u20241d945.storage.application.internal.outboundservices.acl;


import com.coldchain.storage.platform.u20241d945.storage.application.exceptions.RoomNotFoundException;
import com.coldchain.storage.platform.u20241d945.storage.domain.exceptions.InvalidBookingException;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.acl.StorageContextFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/** Translates the public storage lookup into booking registration outcomes. */
@Service
@RequiredArgsConstructor
public class ExternalStorageService {
    private final StorageContextFacade storage;

    /**
     * Requires a well-formed code for an existing room.
     *
     * @param roomCode the operation's storage reference
     */
    public void requireExistingProduct(String roomCode) {
        switch (storage.checkRoom(roomCode)) {
            case FOUND -> {
                return;
            }
            case INVALID_CODE -> throw new InvalidBookingException("roomCode", "validation.roomCode.format");
            case NOT_FOUND -> throw new RoomNotFoundException(roomCode);
        }
    }
}
