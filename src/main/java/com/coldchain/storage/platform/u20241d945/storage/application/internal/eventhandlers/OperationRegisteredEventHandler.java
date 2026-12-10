package com.coldchain.storage.platform.u20241d945.storage.application.internal.eventhandlers;




import com.coldchain.storage.platform.u20241d945.storage.domain.model.valueobjects.RoomCode;
import com.coldchain.storage.platform.u20241d945.storage.domain.repositories.RoomRepository;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.events.OperationRegisteredEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/** Applies the registered amount to the room in the operation's transaction. */
@Component
@RequiredArgsConstructor
public class OperationRegisteredEventHandler {
    private final RoomRepository rooms;

    /**
     * Changes the selected room only if its preferred quantity differs.
     *
     * @param event the registration notification
     */
    @EventListener
    public void on(OperationRegisteredEvent event) {
        var product = rooms.findByCode(new RoomCode(event.roomCode()))
                .orElseThrow(() -> new IllegalStateException("Room disappeared during registration: " + event.roomCode()));
        if (!product.getAmount().equals(event.amount())) {
            product.updateAmount(event.amount());
            rooms.updateAmount(product);
        }
    }
}
