package kg.devcats.internlabs.systemraffleaward.participant.kafka;

import kg.devcats.internlabs.systemraffleaward.participant.dto.EventOccurredDto;
import kg.devcats.internlabs.systemraffleaward.participant.service.ParticipantService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EventOccurredListener {

    private final ParticipantService participantService;

    @KafkaListener(
        topics = "event-occurred",
        groupId = "participant-service"
    )
    public void onMessage(EventOccurredDto event) {
        participantService.process(event);
    }
}
