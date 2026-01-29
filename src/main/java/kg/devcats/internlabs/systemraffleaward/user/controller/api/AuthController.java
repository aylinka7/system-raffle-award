package kg.devcats.internlabs.systemraffleaward.user.controller.api;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import kg.devcats.internlabs.systemraffleaward.user.config.AppSecurityProperties;
import kg.devcats.internlabs.systemraffleaward.user.exception.UnauthorizedException;
import kg.devcats.internlabs.systemraffleaward.user.payload.request.LoginRequest;
import kg.devcats.internlabs.systemraffleaward.user.payload.response.TokenResponse;
import kg.devcats.internlabs.systemraffleaward.user.service.AuthService;
import kg.devcats.internlabs.systemraffleaward.user.service.CookieUtils;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {
  private final AuthService auth;
  private final CookieUtils cookies;
  private final AppSecurityProperties props;

  @PostMapping("/login")
  public TokenResponse login(
      @Valid @RequestBody LoginRequest req,
      HttpServletResponse resp
  ) {
    var result = auth.login(req);
    cookies.setRefreshCookie(resp, result.refresh().rawToken(), result.refresh().expiresAt());
    return new TokenResponse(result.accessToken(), "Bearer", result.expiresInSeconds());
  }

  @PostMapping("/refresh")
  public TokenResponse refresh(HttpServletRequest request, HttpServletResponse resp) {
    String rawRefresh = readCookie(request, props.refreshCookieName());
    if (rawRefresh == null) {
      throw new UnauthorizedException("Missing refresh cookie");
    }

    var result = auth.refresh(rawRefresh);
    cookies.setRefreshCookie(resp, result.refresh().rawToken(), result.refresh().expiresAt());
    return new TokenResponse(result.accessToken(), "Bearer", result.expiresInSeconds());
  }

  @PostMapping("/logout")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void logout(HttpServletRequest request, HttpServletResponse resp) {
    String rawRefresh = readCookie(request, props.refreshCookieName());
    auth.logout(rawRefresh);
    cookies.clearRefreshCookie(resp);
  }

  private String readCookie(HttpServletRequest request, String name) {
    Cookie[] cs = request.getCookies();
    if (cs == null) return null;
    for (Cookie c : cs) {
      if (name.equals(c.getName())) return c.getValue();
    }
    return null;
  }
}
