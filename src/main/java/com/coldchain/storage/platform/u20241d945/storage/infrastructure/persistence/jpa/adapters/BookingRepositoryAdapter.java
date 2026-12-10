package com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.adapters;


import com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates.Booking;
import com.coldchain.storage.platform.u20241d945.storage.domain.repositories.BookingRepository;
import com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.assemblers.OperationPersistenceAssembler;
import com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.repositories.OperationJpaRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/** Implements operation inserts and returns generated values at database precision. */
@Repository
@RequiredArgsConstructor
public class BookingRepositoryAdapter implements BookingRepository {
    private final OperationJpaRepository operations;
    private final EntityManager entityManager;

    @Override
    public SavedBooking insert(Booking booking) {
        var entity = operations.saveAndFlush(OperationPersistenceAssembler.newEntity(booking));
        entityManager.refresh(entity);
        return OperationPersistenceAssembler.toSavedOperation(entity);
    }
}
