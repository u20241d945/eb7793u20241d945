package com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.transform;


import com.coldchain.storage.platform.u20241d945.storage.domain.repositories.BookingRepository;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.resources.BookingResource;

import static com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.transform.CreateBookingCommandFromResourceAssembler.TIMESTAMP_FORMAT;

/** Maps a saved booking and its audit metadata to the POST response. */
public final class BookingResourceFromAggregateAssembler {
    private BookingResourceFromAggregateAssembler() {
    }

    public static BookingResource toResource(BookingRepository.SavedBooking saved) {
        var operation = saved.booking();
        return new BookingResource(operation.id(), operation.roomCode(), operation.amount(),
                operation.bookingStatus().name(), operation.generatedAt().format(TIMESTAMP_FORMAT), saved.createdAt(),
                saved.updatedAt());
    }
}
