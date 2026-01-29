package kg.devcats.internlabs.systemraffleaward.eventproducer.payload.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CancelEventRequest {

    @NotNull(message = "Participant ID is required")
    private UUID participantId;

    @NotNull(message = "Event ID to cancel is required")
    private UUID eventIdToCancel;
}