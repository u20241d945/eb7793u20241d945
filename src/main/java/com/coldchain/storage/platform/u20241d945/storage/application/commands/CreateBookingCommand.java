package com.coldchain.storage.platform.u20241d945.storage.application.commands;



import com.coldchain.storage.platform.u20241d945.storage.domain.model.valueobjects.BookingStatus;

import java.time.LocalDateTime;

/** Contains the values for registering a booking. */
public record CreateBookingCommand(String roomCode, Integer amount, BookingStatus bookingStatus,
                                   LocalDateTime generatedAt) {
}
