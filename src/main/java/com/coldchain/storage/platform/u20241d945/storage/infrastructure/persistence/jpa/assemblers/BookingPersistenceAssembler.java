package com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.assemblers;


import com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates.Booking;
import com.coldchain.storage.platform.u20241d945.storage.domain.repositories.BookingRepository;
import com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.entities.BookingPersistenceEntity;

/** Maps an operation to JPA and restores it with its persisted audit metadata. */
public final class BookingPersistenceAssembler {
    private BookingPersistenceAssembler() {
    }

    public static BookingPersistenceEntity newEntity(Booking booking) {
        return new BookingPersistenceEntity(booking.roomCode(), booking.amount(), booking.bookingStatus(),
                booking.generatedAt());
    }

    public static BookingRepository.SavedBooking toSavedOperation(BookingPersistenceEntity entity) {
        var operation = new Booking(entity.getId(), entity.getRoomCode(), entity.getAmount(),
                entity.getBookingStatus(), entity.getGeneratedAt());
        return new BookingRepository.SavedBooking(operation, entity.getCreatedAt(), entity.getUpdatedAt());
    }
}
