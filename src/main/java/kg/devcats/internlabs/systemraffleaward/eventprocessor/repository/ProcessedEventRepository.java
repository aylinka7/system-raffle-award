package kg.devcats.internlabs.systemraffleaward.eventprocessor.repository;

import kg.devcats.internlabs.systemraffleaward.eventprocessor.entity.ProcessedEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProcessedEventRepository
        extends JpaRepository<ProcessedEvent, UUID> {
}
