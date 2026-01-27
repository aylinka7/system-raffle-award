package kg.devcats.internlabs.systemraffleaward.participant.dto;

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
 * @param type event type "PURCHASED", "CANCELED" and others.
 * @param points add points example 100
 */
public record EventOccurredDto(UUID eventId, UUID userId, String type, Integer points) {
}
