package kg.devcats.internlabs.systemraffleaward.common;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * the event comes in JSON format
 * {
 *   "eventId": "b9a7b8c1-3b6d-4c5a-9c8a-12bfa22e9999",
 *   "userId": "d2f6a7f9-1111-4444-9999-acde12345678",
 *   "type": "PURCHASED",
 *   "points": 100
 * }
 *
 * @param eventId event id example "b9a7b8c1-3b6d-4c5a-9c8a-12bfa22e9999"
 * @param userId user id example "d2f6a7f9-1111-4444-9999-acde12345678"
 * @param type event type "PURCHASED" and others.
 * @param eventKind EVENT_OCCURRED or EVENT_CANCELED
 * @param points add points example 100
 * @param createdAt time when event is created
 * @param eventToCancel not null if eventKind = EVENT_CANCELED
 */
public record EventDto(
        UUID eventId,
        UUID userId,
        String type,
        EventKind eventKind,
        Integer points,
        OffsetDateTime createdAt,
        UUID eventToCancel) {

    public static EventDto occurred(UUID eventId, UUID userId, String type,
                                    Integer points, OffsetDateTime createdAt) {
        return new EventDto(
                eventId,
                userId,
                type,
                EventKind.EVENT_OCCURRED,
                points,
                createdAt,
                null
        );
    }

    public static EventDto cancelled(UUID eventId, UUID userId,
                                     UUID eventToCancel, OffsetDateTime createdAt) {
        return new EventDto(
                eventId,
                userId,
                null,
                EventKind.EVENT_CANCELED,
                null,
                createdAt,
                eventToCancel
        );
    }
}
