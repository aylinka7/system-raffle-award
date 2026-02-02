package kg.devcats.internlabs.systemraffleaward.admin.payload.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record SpinCostConfigRequest (
    @NotNull(message = "Cost points is required")
    @Min(value = 1, message = "Cost points must be at least 1")
    Integer costPoints,

    @Size(max = 512, message = "Reason must be less than 512 characters")
    String reason
) {}
