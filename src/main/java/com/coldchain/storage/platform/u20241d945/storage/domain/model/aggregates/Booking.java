package com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates;



import com.coldchain.storage.platform.u20241d945.storage.domain.exceptions.InvalidBookingException;
import com.coldchain.storage.platform.u20241d945.storage.domain.model.valueobjects.BookingStatus;

import java.time.LocalDateTime;

/**
 * A registered booking that establishes a room.
 *
 * @param id the generated identifier, or null for a new booking
 * @param productCode the external identifier of the referenced product
 * @param amount amount between 1 and 10000 inclusive
 * @param bookingStatus the status of the booking
 * @param generatedAt when the booking was generated, in server-local time
 */
public record Booking(Long id, String productCode, Integer amount, BookingStatus bookingStatus,
                      LocalDateTime generatedAt) {
    public Booking {
        if (productCode == null || productCode.isBlank()) {
            throw new InvalidBookingException("productCode", "validation.productCode.required");
        }
        if (amount == null) {
            throw new InvalidBookingException("amount", "validation.amount.required");
        }
        if (amount < 1 || amount > 10000) {
            throw new InvalidBookingException("amount", "validation.amount.range");
        }
        if (bookingStatus == null) {
            throw new InvalidBookingException("bookingStatus", "validation.bookingStatus.required");
        }
        if (generatedAt == null) {
            throw new InvalidBookingException("generatedAt", "validation.generatedAt.required");
        }
        if (id == null && generatedAt.isAfter(LocalDateTime.now())) {
            throw new InvalidBookingException("generatedAt", "validation.generatedAt.future");
        }
    }
}
