package kg.devcats.internlabs.systemraffleaward.user.payload.response;

public record TokenResponse(
    String accessToken,
    String tokenType,
    long expiresInSeconds
) {
}
