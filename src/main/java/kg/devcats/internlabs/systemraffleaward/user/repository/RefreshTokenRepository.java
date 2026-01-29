package kg.devcats.internlabs.systemraffleaward.user.repository;

import kg.devcats.internlabs.systemraffleaward.user.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID> {
  Optional<RefreshToken> findByTokenHash(String tokenHash);

  List<RefreshToken> findAllByUser_IdAndRevokedFalse(UUID userId);
}
