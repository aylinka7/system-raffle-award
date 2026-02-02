package kg.devcats.internlabs.systemraffleaward.eventproducer.payload.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class NewEventRequest {

    @NotNull(message = "Participant ID is required")
    private UUID participantId;

    @NotBlank(message = "Event type is required")
    private String eventType; // PURCHASE, CURRENCY_EXCHANGE, etc.

    @NotNull(message = "Points are required")
    @Min(value = 1, message = "Points must be at least 1")
    private Integer points;
}
