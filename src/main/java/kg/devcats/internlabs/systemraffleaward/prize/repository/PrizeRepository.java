package kg.devcats.internlabs.systemraffleaward.prize.repository;

import kg.devcats.internlabs.systemraffleaward.prize.entity.Prize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PrizeRepository extends JpaRepository<Prize, UUID> {

  List<Prize> findAllByIsActiveTrue();
  Optional<Prize> findByIdAndIsActiveTrue(UUID id);
}
