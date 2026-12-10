package com.coldchain.storage.platform.u20241d945.storage.domain.repositories;



import com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates.Booking;

import java.time.Instant;

/** Defines how to record bookings. */
public interface BookingRepository {
    /**
     * Inserts a new booking.
     *
     * @param booking the validated booking to insert
     * @return the booking with its generated ID and stored audit timestamps
     */
    SavedBooking insert(Booking booking);

    /**
     * Carries the persisted aggregate and its audit metadata.
     *
     * @param booking the saved aggregate
     * @param createdAt when the record was created
     * @param updatedAt when the record was last updated
     */
    record SavedBooking(Booking booking, Instant createdAt, Instant updatedAt) {
    }
}
