package com.coldchain.storage.platform.u20241d945.storage.interfaces.events;

/**
 * Notifies the catalog that an operation was registered.
 *
 * @param roomCode the code of the affected room
 * @param amount the operation quantity to apply as the room preference
 */
public record OperationRegisteredEvent(String roomCode, Integer amount) {
}
