package com.coldchain.storage.platform.u20241d945.storage.interfaces.events;

/**
 * Notifies the catalog that an operation was registered.
 *
 * @param roomCode the code of the affected room
 * @param amount the operation amount to apply as the room
 */
public record BookingRegisteredEvent(String roomCode, Integer amount) {
}
