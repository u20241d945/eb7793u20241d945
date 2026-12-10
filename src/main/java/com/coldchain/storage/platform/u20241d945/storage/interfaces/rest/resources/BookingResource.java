package com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

/** Public representation of a registered booking, including its stored audit timestamps. */
public record BookingResource(Long id, String roomCode, Integer amount, String bookingStatus,
                              @Schema(example = "2026-01-15 10:30:00") String generatedAt,
                              Instant createdAt, Instant updatedAt) {
}
