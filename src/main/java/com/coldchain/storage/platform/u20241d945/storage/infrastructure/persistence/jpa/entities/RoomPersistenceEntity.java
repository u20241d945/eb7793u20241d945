package com.coldchain.storage.platform.u20241d945.storage.infrastructure.persistence.jpa.entities;


import com.coldchain.storage.platform.u20241d945.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;

/** Maps a coldRoom to the table. */
@Entity(name = "ColdRoom")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class RoomPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false, unique = true, length = 8)
    private String code;

    @Column(nullable = false)
    private String location;

    @Setter
    @Column(nullable = false)
    private Integer amount;

    @Setter
    @Column(nullable = false)
    private String unit;
}
