package com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.assemblers;



import com.coldchain.storage.platform.u20241d945.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u20241d945.storage.domain.model.valueobjects.RoomCode;
import com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.entities.RoomPersistenceEntity;

/** Maps a product between the storage domain and its persistence model. */
public final class ProductPersistenceAssembler {
    private ProductPersistenceAssembler() {
    }

    public static ColdRoom toDomain(RoomPersistenceEntity entity) {
        return new ColdRoom(entity.getId(), new RoomCode(entity.getCode()), entity.getLocation(),
                entity.getAmount(),entity.getUnit());
    }

    public static RoomPersistenceEntity newEntity(ColdRoom product) {
        return new RoomPersistenceEntity(product.getCode().value(), product.getLocation(), product.getAmount(),product.getUnit());
    }
}
