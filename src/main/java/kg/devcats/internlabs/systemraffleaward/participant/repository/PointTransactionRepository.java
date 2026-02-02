package kg.devcats.internlabs.systemraffleaward.participant.repository;

import kg.devcats.internlabs.systemraffleaward.participant.entity.PointTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PointTransactionRepository
        extends JpaRepository<PointTransaction, UUID> {
}
