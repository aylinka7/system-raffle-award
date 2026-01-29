package kg.devcats.internlabs.systemraffleaward.participant.api;

import kg.devcats.internlabs.systemraffleaward.common.EventDto;

public interface ParticipantService {
    void addScoresToParticipant(EventDto event);
}
