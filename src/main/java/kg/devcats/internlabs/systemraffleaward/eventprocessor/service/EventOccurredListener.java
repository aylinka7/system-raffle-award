package kg.devcats.internlabs.systemraffleaward.eventprocessor.service;

import kg.devcats.internlabs.systemraffleaward.eventprocessor.entity.ProcessedEvent;
import kg.devcats.internlabs.systemraffleaward.eventprocessor.repository.ProcessedEventRepository;
import kg.devcats.internlabs.systemraffleaward.participant.dto.EventOccurredDto;
import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import kg.devcats.internlabs.systemraffleaward.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.UUID;

@Service("eventProcessorEventOccurredListener")
public class EventOccurredListener {

    @Autowired
    ProcessedEventRepository processedEventRepository;
    @Autowired
    UserRepository userRepository;

    @KafkaListener(
            topics = "event-occurred",
            groupId = "event-processor"
    )
    public void onMessage(EventOccurredDto dto) {
        UUID eventId = dto.eventId();


        if (processedEventRepository.existsById(eventId)) {
            return;
        }

        User userRef = userRepository.getReferenceById(dto.userId());


        OffsetDateTime now = OffsetDateTime.now();

        ProcessedEvent event = new ProcessedEvent();
        event.setId(eventId);
        event.setUser(userRef);
        event.setType(dto.type());
        event.setPoints(dto.points());
        event.setStatus("RECEIVED");
        event.setCreatedAt(now);

        event.setProcessedAt(now);

        processedEventRepository.save(event);


        event.setStatus("PROCESSED");
        event.setProcessedAt(OffsetDateTime.now());
        processedEventRepository.save(event);

    }
}
