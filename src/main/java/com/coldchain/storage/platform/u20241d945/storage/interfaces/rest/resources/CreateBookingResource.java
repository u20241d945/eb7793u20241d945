package com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** Input fields for registering a booking. */
public record CreateBookingResource(
        @Schema(pattern = "CC-[0-9]{6}", example = "CC-000001")
        @NotBlank(message = "{validation.roomCode.required}") String roomCode,
        @Schema(example = "25")
        @NotNull(message = "{validation.amount.required}")
        @Min(value = 1, message = "{validation.amount.range}")
        @Max(value = 10000, message = "{validation.amount.range}") Integer amount,
        @Schema(allowableValues = {"PENDING", "COMPLETED","CANCELLED,REJECTED"}, example = "PENDING")
        @NotBlank(message = "{validation.bookingStatus.required}") String bookingStatus,
        @Schema(description = "Server-local timestamp in yyyy-MM-dd HH:mm:ss format", example = "2026-01-15 10:30:00")
        @NotBlank(message = "{validation.generatedAt.required}") String generatedAt) {
}
