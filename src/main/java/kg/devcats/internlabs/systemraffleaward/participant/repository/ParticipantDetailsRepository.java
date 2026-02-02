package kg.devcats.internlabs.systemraffleaward.participant.repository;

import kg.devcats.internlabs.systemraffleaward.participant.entity.ParticipantDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ParticipantDetailsRepository
        extends JpaRepository<ParticipantDetail, UUID> {
}
