package kg.devcats.internlabs.systemraffleaward.eventproducer.service;

import kg.devcats.internlabs.systemraffleaward.common.EventDto;
import kg.devcats.internlabs.systemraffleaward.eventproducer.payload.request.CancelEventRequest;
import kg.devcats.internlabs.systemraffleaward.eventproducer.payload.request.NewEventRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Slf4j
@Service
public class EventProducerService {

    private final KafkaTemplate<String, EventDto> kafkaTemplate;


    public EventProducerService(KafkaTemplate<String, EventDto> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public UUID send(NewEventRequest request) {
        UUID eventId = UUID.randomUUID();
        UUID userId = request.getParticipantId();
        String type = request.getEventType();
        Integer points = request.getPoints();
        OffsetDateTime createdAt = OffsetDateTime.now();

        log.info("Creating EVENT_OCCURRED: eventId={}, userId={}, type={}, points={}",
                eventId, userId, type, points);

        EventDto event = EventDto.occurred(eventId, userId, type, points, createdAt);

        sendToKafka(userId.toString(), event);

        return eventId;
    }

    public UUID cancel(CancelEventRequest request) {
        UUID eventId = UUID.randomUUID();
        UUID userId = request.getParticipantId();
        UUID eventToCancel = request.getEventIdToCancel();
        OffsetDateTime createdAt = OffsetDateTime.now();

        log.info("Creating EVENT_CANCELED: eventId={}, userId={}, eventToCancel={}",
                eventId, userId, eventToCancel);

        EventDto event = EventDto.cancelled(eventId, userId, eventToCancel, createdAt);

        sendToKafka(userId.toString(), event);

        return eventId;
    }

    private void sendToKafka(String key, EventDto event) {
        CompletableFuture<SendResult<String, EventDto>> future =
                kafkaTemplate.send("events", key, event);

        future.whenComplete((result, exception) -> {
            if (exception == null) {
                log.info("Event sent successfully: eventId={}, topic={}, partition={}, offset={}",
                        event.eventId(),
                        result.getRecordMetadata().topic(),
                        result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset());
            } else {
                log.error("Failed to send event: eventId={}, error={}",
                        event.eventId(), exception.getMessage());
            }
        });
    }
}