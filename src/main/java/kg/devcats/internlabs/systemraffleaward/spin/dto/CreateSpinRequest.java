package kg.devcats.internlabs.systemraffleaward.spin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateSpinRequest {

    @NotNull(message = "User ID is required")
    private UUID userId;
}
