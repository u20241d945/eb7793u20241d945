package com.coldchain.storage.platform.u20241d945.storage.interfaces.acl;

/** Public storage contract for checking room references. */
public interface StorageContextFacade {
    /**
     * Checks the format and existence of a room code.
     *
     * @param code the external room code
     * @return the outcome of the storage lookup
     */
    RoomLookup checkRoom(String code);

    /** Outcomes visible to callers of the storage facade. */
    enum RoomLookup {
        FOUND,
        INVALID_CODE,
        NOT_FOUND
    }
}
