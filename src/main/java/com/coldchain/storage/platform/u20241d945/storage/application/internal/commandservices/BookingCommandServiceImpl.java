package com.coldchain.storage.platform.u20241d945.storage.application.internal.commandservices;


import com.coldchain.storage.platform.u20241d945.storage.application.commands.CreateBookingCommand;
import com.coldchain.storage.platform.u20241d945.storage.application.commandservices.BookingCommandService;
import com.coldchain.storage.platform.u20241d945.storage.application.internal.outboundservices.acl.ExternalStorageService;
import com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates.Booking;
import com.coldchain.storage.platform.u20241d945.storage.domain.repositories.BookingRepository;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.events.BookingRegisteredEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Validates a booking and registers it for a storage room. */
@Service
@RequiredArgsConstructor
public class BookingCommandServiceImpl implements BookingCommandService {
    private final BookingRepository operations;
    private final ExternalStorageService catalog;
    private final ApplicationEventPublisher events;

    @Override
    @Transactional
    public BookingRepository.SavedBooking handle(CreateBookingCommand command) {
        var operation = new Booking(null, command.roomCode(), command.amount(), command.bookingStatus(),
                command.generatedAt());
        catalog.requireExistingProduct(operation.roomCode());
        var saved = operations.insert(operation);
        events.publishEvent(new BookingRegisteredEvent(operation.roomCode(), operation.amount()));
        return saved;
    }
}
