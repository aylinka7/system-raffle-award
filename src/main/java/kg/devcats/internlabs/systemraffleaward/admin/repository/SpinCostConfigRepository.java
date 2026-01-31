package kg.devcats.internlabs.systemraffleaward.admin.repository;

import kg.devcats.internlabs.systemraffleaward.admin.entity.SpinCostConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpinCostConfigRepository extends JpaRepository<SpinCostConfig, Long> {
    Optional<SpinCostConfig> findFirstByOrderByCreatedAtDesc();
}
