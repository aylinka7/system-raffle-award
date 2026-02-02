package kg.devcats.internlabs.systemraffleaward.eventproducer.payload.response;

import java.time.OffsetDateTime;
import java.util.UUID;

public record EventResponse(
        UUID eventId,
        String status,
        String message,
        OffsetDateTime timestamp
) {
    public static EventResponse success(UUID eventId, String message) {
        return new EventResponse(eventId, "ACCEPTED", message, OffsetDateTime.now());
    }

    public static EventResponse error(String message) {
        return new EventResponse(null, "FAILED", message, OffsetDateTime.now());
    }
}