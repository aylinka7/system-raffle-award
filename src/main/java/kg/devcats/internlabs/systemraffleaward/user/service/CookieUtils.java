package kg.devcats.internlabs.systemraffleaward.user.service;

import jakarta.servlet.http.HttpServletResponse;
import kg.devcats.internlabs.systemraffleaward.user.config.AppSecurityProperties;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;

@Component
@AllArgsConstructor
public class CookieUtils {
  private final AppSecurityProperties props;

  public void setRefreshCookie(HttpServletResponse resp, String rawRefresh, Instant expiresAt) {
    long maxAgeSeconds = Duration.between(Instant.now(), expiresAt).toSeconds();
    if (maxAgeSeconds < 0) maxAgeSeconds = 0;

    ResponseCookie cookie = ResponseCookie.from(props.refreshCookieName(), rawRefresh)
        .httpOnly(true)
        .secure(props.refreshCookieSecure())
        .path(props.refreshCookiePath())
        .maxAge(maxAgeSeconds)
        .sameSite(props.refreshCookieSameSite())
        .build();

    resp.addHeader("Set-Cookie", cookie.toString());
  }

  public void clearRefreshCookie(HttpServletResponse resp) {
    ResponseCookie cookie = ResponseCookie.from(props.refreshCookieName(), "")
        .httpOnly(true)
        .secure(props.refreshCookieSecure())
        .path(props.refreshCookiePath())
        .maxAge(0)
        .sameSite(props.refreshCookieSameSite())
        .build();

    resp.addHeader("Set-Cookie", cookie.toString());
  }
}
