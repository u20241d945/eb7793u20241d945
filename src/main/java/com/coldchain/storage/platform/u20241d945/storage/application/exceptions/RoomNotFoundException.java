package com.coldchain.storage.platform.u20241d945.storage.application.exceptions;

import lombok.Getter;

/** Indicates that an operation references a valid code absent from the storage. */
@Getter
public class RoomNotFoundException extends RuntimeException {
    private final String roomCode;

    public RoomNotFoundException(String roomCode) {
        super("room " + roomCode + " was not found.");
        this.roomCode = roomCode;
    }
}
