package kg.devcats.internlabs.systemraffleaward.user.service;

import kg.devcats.internlabs.systemraffleaward.user.config.AppSecurityProperties;
import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Set;

@AllArgsConstructor
@Service
public class JwtService {
  private final JwtEncoder encoder;
  private final AppSecurityProperties props;


  public String issueAccessToken(User user, Set<String> scopes) {
    Instant now = Instant.now();
    Instant exp = now.plus(props.accessTokenMinutes(), ChronoUnit.MINUTES);

    String scopeStr = String.join(" ", scopes);

    JwtClaimsSet claims = JwtClaimsSet.builder()
        .issuer(props.issuer())
        .issuedAt(now)
        .expiresAt(exp)
        .subject(user.getId().toString())
        .claim("email", user.getEmail())
        .claim("name", user.getName())
        .claim("scope", scopeStr)
        .claim("jti", java.util.UUID.randomUUID().toString())
        .build();

    return encoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
  }

  public long accessTokenExpiresInSeconds() {
    return props.accessTokenMinutes() * 60L;
  }
}
