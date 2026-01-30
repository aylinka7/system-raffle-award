package kg.devcats.internlabs.systemraffleaward.user.payload.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @Email
    @NotBlank
    String email,

    @NotBlank
    @Size(min = 2, max = 64)
    String name,

    @NotBlank
    @Size(min = 8, max = 255)
    String password
) {
}
