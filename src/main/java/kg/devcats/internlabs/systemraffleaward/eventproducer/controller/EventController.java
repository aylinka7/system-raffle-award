package kg.devcats.internlabs.systemraffleaward.eventproducer.controller;

import jakarta.validation.Valid;
import kg.devcats.internlabs.systemraffleaward.eventproducer.payload.request.CancelEventRequest;
import kg.devcats.internlabs.systemraffleaward.eventproducer.payload.request.NewEventRequest;
import kg.devcats.internlabs.systemraffleaward.eventproducer.payload.response.EventResponse;
import kg.devcats.internlabs.systemraffleaward.eventproducer.service.EventProducerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventProducerService producerService;

    public EventController(EventProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/new-event")
    public ResponseEntity<EventResponse> createEvent(
            @Valid @RequestBody NewEventRequest request) {

        log.info("Received new event request: userId={}, type={}, points={}",
                request.getParticipantId(), request.getEventType(), request.getPoints());
        try {
            UUID eventId = producerService.send(request);

            log.info("Event created successfully: eventId={}", eventId);
            return ResponseEntity
                    .status(HttpStatus.ACCEPTED)
                    .body(EventResponse.success(eventId, "Event sent to processing queue"));

        } catch (Exception e) {
            log.error("Failed to create event: {}", e.getMessage());

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(EventResponse.error(e.getMessage()));
        }
    }

    @PostMapping("/cancel-event")
    public ResponseEntity<EventResponse> cancelEvent(
            @Valid @RequestBody CancelEventRequest request) {

        log.info("Received cancel request: userId={}, eventToCancel={}",
                request.getParticipantId(), request.getEventIdToCancel());

        try {
            UUID eventId = producerService.cancel(request);
            log.info("Cancellation created successfully: eventId={}", eventId);

            return ResponseEntity
                    .status(HttpStatus.ACCEPTED)
                    .body(EventResponse.success(eventId, "Cancellation sent to processing queue"));

        } catch (Exception e) {
            log.error("Failed to cancel event: {}", e.getMessage());

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(EventResponse.error(e.getMessage()));
        }
    }
}