package kg.devcats.internlabs.systemraffleaward.eventproducer.controller;

import jakarta.validation.Valid;
import kg.devcats.internlabs.systemraffleaward.eventproducer.payload.request.CancelEventRequest;
import kg.devcats.internlabs.systemraffleaward.eventproducer.payload.request.NewEventRequest;
import kg.devcats.internlabs.systemraffleaward.eventproducer.service.EventProducerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/events")
public class EventController {

    private final EventProducerService producerService;

    public EventController(EventProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/new-event")
    public ResponseEntity<?> createEvent(
            @Valid @RequestBody NewEventRequest request) {
        producerService.send(request);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @PostMapping("/cancel-event")
    public ResponseEntity<?> cancelEvent(
            @Valid @RequestBody CancelEventRequest request) {
        producerService.cancel(request);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }
}
