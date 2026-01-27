package kg.devcats.internlabs.systemraffleaward.eventproducer.service;

import kg.devcats.internlabs.systemraffleaward.eventproducer.payload.request.CancelEventRequest;
import kg.devcats.internlabs.systemraffleaward.eventproducer.payload.request.NewEventRequest;
import kg.devcats.internlabs.systemraffleaward.participant.dto.EventOccurredDto;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class EventProducerService {

    private final KafkaTemplate<String, EventOccurredDto> kafkaTemplate;

    public EventProducerService(KafkaTemplate<String, EventOccurredDto> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(NewEventRequest eventRequest) {
        UUID participantId = eventRequest.getParticipantId();
        UUID eventId = UUID.randomUUID();
        String type = eventRequest.getEventType();
        Integer points = eventRequest.getPoints();

        EventOccurredDto eventOccurredDto = new EventOccurredDto(eventId, participantId, type, points);

        String kafkaKey = participantId.toString();
        kafkaTemplate.send("event-occurred", kafkaKey, eventOccurredDto);
    }

    public void cancel(CancelEventRequest eventRequest) {
        UUID eventIdToCancel = eventRequest.getEventIdToCancel();
        UUID eventId = UUID.randomUUID();


    }
}
