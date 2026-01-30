package kg.devcats.internlabs.systemraffleaward.user.service;

import jakarta.transaction.Transactional;
import kg.devcats.internlabs.systemraffleaward.user.config.AppSecurityProperties;
import kg.devcats.internlabs.systemraffleaward.user.entity.RefreshToken;
import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import kg.devcats.internlabs.systemraffleaward.user.exception.UnauthorizedException;
import kg.devcats.internlabs.systemraffleaward.user.repository.RefreshTokenRepository;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

@Service
public class RefreshTokenService {
  private final RefreshTokenRepository repo;
  private final AppSecurityProperties props;
  private final SecureRandom random;

  public RefreshTokenService(RefreshTokenRepository repo, AppSecurityProperties props) {
    this.repo = repo;
    this.props = props;
    random = new SecureRandom();
  }

  public record IssuedRefresh(String rawToken, Instant expiresAt) {
  }

  public IssuedRefresh issue(User user) {
    String raw = generateOpaqueToken();
    String hash = TokenHasher.sha256Hex(raw, props.refreshPepper());
    Instant exp = Instant.now().plus(props.refreshTokenDays(), ChronoUnit.DAYS);

    repo.save(new RefreshToken(user, hash, exp));
    return new IssuedRefresh(raw, exp);
  }

  @Transactional
  public User validateAndRotate(String rawRefresh) {
    String hash = TokenHasher.sha256Hex(rawRefresh, props.refreshPepper());
    RefreshToken rt = repo.findByTokenHash(hash)
        .orElseThrow(() -> new UnauthorizedException("Invalid refresh token"));

    if (rt.isRevoked() || rt.isExpired()) {
      throw new UnauthorizedException("Refresh token expired or revoked");
    }

    // reuse detection (упрощённо):
    // если usedAt уже стоит — значит этот refresh кто-то уже применял раньше => компрометация => вырубаем все активные refresh для юзера
    if (rt.getUsedAt() != null) {
      revokeAllForUser(rt.getUser().getId());
      throw new UnauthorizedException("Refresh token reuse detected");
    }

    rt.markUsedNow(); // пометили использованным
    return rt.getUser();
  }

  @Transactional
  public void revokeAllForUser(UUID userId) {
    List<RefreshToken> active = repo.findAllByUser_IdAndRevokedFalse(userId);
    active.forEach(RefreshToken::revoke);
  }

  private String generateOpaqueToken() {
    byte[] bytes = new byte[32]; // 256-bit
    random.nextBytes(bytes);
    return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
  }
}
