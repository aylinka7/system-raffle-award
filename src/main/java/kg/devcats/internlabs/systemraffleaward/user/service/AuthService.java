package kg.devcats.internlabs.systemraffleaward.user.service;

import jakarta.transaction.Transactional;
import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import kg.devcats.internlabs.systemraffleaward.user.exception.UnauthorizedException;
import kg.devcats.internlabs.systemraffleaward.user.exception.UserAlreadyExistsException;
import kg.devcats.internlabs.systemraffleaward.user.payload.request.LoginRequest;
import kg.devcats.internlabs.systemraffleaward.user.payload.request.RegisterRequest;
import kg.devcats.internlabs.systemraffleaward.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AuthService {
  private final UserRepository userRepository;
  private final PasswordEncoder encoder;
  private final JwtService jwtService;
  private final RefreshTokenService refreshService;

  public AuthService(UserRepository userRepository,
                     PasswordEncoder encoder,
                     JwtService jwtService,
                     RefreshTokenService refreshService) {
    this.userRepository = userRepository;
    this.encoder = encoder;
    this.jwtService = jwtService;
    this.refreshService = refreshService;
  }

  @Transactional
  public User register(RegisterRequest req) {
    String email = normalizeEmail(req.email());
    if (userRepository.existsByEmail(email)) {
      throw new UserAlreadyExistsException("Email already registered");
    }
    String hash = encoder.encode(req.password());
    User u = new User();
    u.setName(req.name());
    u.setEmail(req.email());
    u.setPasswordHash(hash);
    return userRepository.save(u);
  }

  public record LoginResult(String accessToken, RefreshTokenService.IssuedRefresh refresh, long expiresInSeconds) {
  }

  public LoginResult login(LoginRequest req) {
    String email = normalizeEmail(req.email());
    User user = userRepository.findByEmail(email)
        .filter(User::getIsActive)
        .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));

    if (!encoder.matches(req.password(), user.getPasswordHash())) {
      throw new UnauthorizedException("Invalid credentials");
    }

    // Скоупы: для демо захардкожено. В реале бери из БД ролей/прав.
    Set<String> scopes = Set.of("profile:read");

    String access = jwtService.issueAccessToken(user, scopes);
    var refresh = refreshService.issue(user);

    return new LoginResult(access, refresh, jwtService.accessTokenExpiresInSeconds());
  }

  public LoginResult refresh(String rawRefreshToken) {
    User user = refreshService.validateAndRotate(rawRefreshToken);
    // выдать новый refresh
    var newRefresh = refreshService.issue(user);

    Set<String> scopes = Set.of("profile:read");
    String access = jwtService.issueAccessToken(user, scopes);

    return new LoginResult(access, newRefresh, jwtService.accessTokenExpiresInSeconds());
  }

  public void logout(String rawRefreshToken) {
    if (rawRefreshToken == null || rawRefreshToken.isBlank()) return;
    // Самый надёжный вариант: revoke all user sessions по refresh.
    try {
      User user = refreshService.validateAndRotate(rawRefreshToken); // пометит usedAt или поймает invalid
      refreshService.revokeAllForUser(user.getId());
    } catch (UnauthorizedException ignored) {
      // уже невалидный — ок
    }
  }

  private String normalizeEmail(String email) {
    return email == null ? null : email.trim().toLowerCase();
  }
}
