package kg.devcats.internlabs.systemraffleaward.admin.payload.response;


import java.time.OffsetDateTime;

public record SpinCostConfigResponse (
     Integer costPoints,
     OffsetDateTime createdAt,
     String createdBy,
     String reason
) {}
