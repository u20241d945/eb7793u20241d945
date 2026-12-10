package com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates;


import com.coldchain.storage.platform.u20241d945.storage.domain.model.valueobjects.RoomCode;
import lombok.Getter;

import java.util.Objects;

/** A coold room is registered. */
@Getter
public class ColdRoom {
    private final Long id;
    private final RoomCode code;
    private final String location;
    private Integer amount;
    private String unit;

    /**
     * Creates or restores a room.
     *
     * @param id the generated identifier, or null for a new room
     * @param code the unique code
     * @param location the nonblank display location
     * @param amount the initial positive quantity
     * @param unit the initial positive quantity

     */
    public ColdRoom(Long id, RoomCode code, String location, Integer amount,String unit) {
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Room location is required.");
        }
        this.id = id;
        this.code = Objects.requireNonNull(code, "room code is required.");
        this.location = location;
        this.amount=amount;
        this.unit=unit;
        updateAvailableCapacity(amount);
    }

    /**
     * Updates the quantity preferred for this room.
     *
     * @param quantity the new positive quantity
     */
    public void updateAvailableCapacity(Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Available capacity must be positive.");
        }
        amount = quantity;
    }
}
