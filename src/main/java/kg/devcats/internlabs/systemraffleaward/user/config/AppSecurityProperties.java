package kg.devcats.internlabs.systemraffleaward.user.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.security")
public record AppSecurityProperties(
    String issuer,
    int accessTokenMinutes,
    int refreshTokenDays,
    String refreshCookieName,
    String refreshCookiePath,
    String refreshCookieSameSite,
    boolean refreshCookieSecure,
    String refreshPepper,
    boolean useDevGeneratedKeys
) {
}
