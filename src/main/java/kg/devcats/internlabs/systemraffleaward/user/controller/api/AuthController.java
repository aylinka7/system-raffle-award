package kg.devcats.internlabs.systemraffleaward.user.controller.api;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import kg.devcats.internlabs.systemraffleaward.user.config.AppSecurityProperties;
import kg.devcats.internlabs.systemraffleaward.user.exception.UnauthorizedException;
import kg.devcats.internlabs.systemraffleaward.user.payload.request.LoginRequest;
import kg.devcats.internlabs.systemraffleaward.user.payload.request.RegisterRequest;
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

import java.util.Arrays;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {
  private final AuthService authService;
  private final CookieUtils cookies;
  private final AppSecurityProperties props;

  @PostMapping("/login")
  public TokenResponse login(
          @Valid @RequestBody LoginRequest request,
          HttpServletResponse response
  ) {
    var result = authService.login(request);
    cookies.setRefreshCookie(response, result.refresh().rawToken(), result.refresh().expiresAt());
    return new TokenResponse(result.accessToken(), "Bearer", result.expiresInSeconds());
  }

  @PostMapping("/register")
  public TokenResponse register(
          @Valid @RequestBody RegisterRequest request,
          HttpServletResponse response
  ) {
    var result = authService.register(request);
    cookies.setRefreshCookie(response, result.refresh().rawToken(), result.refresh().expiresAt());
    return new TokenResponse(result.accessToken(), "Bearer", result.expiresInSeconds());
  }

  @PostMapping("/refresh")
  public TokenResponse refresh(
          HttpServletRequest request,
          HttpServletResponse response
  ) {
    String rawRefresh = readCookie(request, props.refreshCookieName())
            .orElseThrow(() -> new UnauthorizedException("Missing refresh cookie"));

    var result = authService.refresh(rawRefresh);
    cookies.setRefreshCookie(response, result.refresh().rawToken(), result.refresh().expiresAt());
    return new TokenResponse(result.accessToken(), "Bearer", result.expiresInSeconds());
  }

  @PostMapping("/logout")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void logout(
          HttpServletRequest request,
          HttpServletResponse response
  ) {
    String rawRefresh = readCookie(request, props.refreshCookieName()).orElse(null);
    authService.logout(rawRefresh);
    cookies.clearRefreshCookie(response);
  }

  private Optional<String> readCookie(
          HttpServletRequest request,
          String name
  ) {
    Cookie[] cookies = request.getCookies();
    if (cookies == null) return Optional.empty();
    return Arrays.stream(cookies)
            .filter(cookie -> cookie.getName().equalsIgnoreCase(name))
            .map(Cookie::getValue)
            .findFirst();
  }
}
