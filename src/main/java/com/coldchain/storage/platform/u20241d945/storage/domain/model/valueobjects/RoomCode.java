package com.coldchain.storage.platform.u20241d945.storage.domain.model.valueobjects;

import java.util.regex.Pattern;

/**
 * Identifies a storage room using the form CC-000000.
 *
 * @param value the room code
 */
public record RoomCode(String value) {
    private static final Pattern FORMAT = Pattern.compile("CC-[0-9]{6}");

    public RoomCode {
        if (value == null || !FORMAT.matcher(value).matches()) {
            throw new IllegalArgumentException("Room code must match CC-[0-9]{6}.");
        }
    }
}
