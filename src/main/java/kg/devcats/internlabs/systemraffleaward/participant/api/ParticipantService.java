package kg.devcats.internlabs.systemraffleaward.participant.api;

import kg.devcats.internlabs.systemraffleaward.common.EventDto;

public interface ParticipantService {

    boolean addScoresToParticipant(EventDto event);

}
