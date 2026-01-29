package kg.devcats.internlabs.systemraffleaward.eventprocessor.service;

import kg.devcats.internlabs.systemraffleaward.eventprocessor.entity.ProcessedEvent;
import kg.devcats.internlabs.systemraffleaward.eventprocessor.repository.ProcessedEventRepository;
import kg.devcats.internlabs.systemraffleaward.participant.api.ParticipantService;
import kg.devcats.internlabs.systemraffleaward.participant.dto.EventOccurredDto;
import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import kg.devcats.internlabs.systemraffleaward.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.UUID;

@Slf4j
@Service("eventProcessorEventOccurredListener")
@RequiredArgsConstructor
public class EventOccurredListener {

    private final ProcessedEventRepository processedEventRepository;
    private final UserRepository userRepository;
    private final ParticipantService participantService;


    @KafkaListener(
            topics = "event-occurred",
            groupId = "event-processor"
    )
    public void onMessage(EventOccurredDto dto) {
        UUID eventId = dto.eventId();
        log.info("EVENT RECEIVED: {}", dto);


        if (processedEventRepository.existsById(eventId)) {
            return;
        }

        OffsetDateTime now = OffsetDateTime.now();

        ProcessedEvent event = new ProcessedEvent();
        event.setId(eventId);
        event.setType(dto.type());
        event.setPoints(dto.points());
        event.setStatus("RECEIVED");
        event.setCreatedAt(now);
        event.setProcessedAt(now);

        try {
            User userRef = userRepository.getReferenceById(dto.userId());
            event.setUser(userRef);
            processedEventRepository.save(event);
        } catch (DataIntegrityViolationException ex) {
            log.warn("Dropping event {} due to data integrity violation", dto.eventId());
            return;
        }


        boolean applied;
        try {
            log.info("calling participant service");
            applied = participantService.addScoresToParticipant(dto);
            log.info("participant service finished");
        } catch (Exception ex) {
            event.setStatus("FAILED");
            event.setProcessedAt(OffsetDateTime.now());
            processedEventRepository.save(event);
            return;
        }

        if(applied) {
            event.setStatus("PROCESSED");
        } else {
            event.setStatus("IGNORED");
        }

        event.setProcessedAt(OffsetDateTime.now());
        processedEventRepository.save(event);

    }
}
