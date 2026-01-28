package kg.devcats.internlabs.systemraffleaward.spin.repository;

import kg.devcats.internlabs.systemraffleaward.spin.entity.Spin;
import kg.devcats.internlabs.systemraffleaward.spin.entity.SpinStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SpinRepository extends JpaRepository<Spin, UUID> {

    @Query("SELECT COUNT(s) FROM Spin s WHERE s.user.id = :userId")
    long countByUserId(@Param("userId") UUID userId);

    @Query("SELECT COUNT(s) FROM Spin s")
    long countAllSpins();
}