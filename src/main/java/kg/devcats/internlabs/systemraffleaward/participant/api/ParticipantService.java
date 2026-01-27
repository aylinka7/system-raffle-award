package kg.devcats.internlabs.systemraffleaward.participant.api;

import kg.devcats.internlabs.systemraffleaward.participant.dto.EventOccurredDto;

public interface ParticipantService {
    void addScoresToParticipant(EventOccurredDto event);
}
