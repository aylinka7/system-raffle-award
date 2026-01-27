package kg.devcats.internlabs.systemraffleaward.eventproducer.payload;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.UUID;

@Getter
@Setter
public class KafkaEvent {
    private UUID eventId;
    private UUID participantId;
    private String eventType;
    private EventKind eventLind;
    private Integer points;
    private Timestamp timestamp;
    private UUID eventIdToCancel; // not null only if eventKind == EVENT_CANCELED
}
