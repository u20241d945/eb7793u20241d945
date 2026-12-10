package com.coldchain.storage.platform.u20241d945.storage.application.commandservices;


import com.coldchain.storage.platform.u20241d945.storage.application.commands.CreateBookingCommand;
import com.coldchain.storage.platform.u20241d945.storage.domain.repositories.BookingRepository;

/** Defines the booking registration use case. */
public interface BookingCommandService {
    /**
     * Registers a booking for an existing room.
     *
     * @param command the booking to register
     * @return the saved booking and its audit metadata
     */
    BookingRepository.SavedBooking handle(CreateBookingCommand command);
}
