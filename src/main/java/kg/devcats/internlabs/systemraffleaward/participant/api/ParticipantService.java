package kg.devcats.internlabs.systemraffleaward.participant.api;

import kg.devcats.internlabs.systemraffleaward.participant.dto.EventOccurredDto;

public interface ParticipantService {
    boolean addScoresToParticipant(EventOccurredDto event);
}
