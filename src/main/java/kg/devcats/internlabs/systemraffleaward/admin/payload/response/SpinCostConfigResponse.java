package kg.devcats.internlabs.systemraffleaward.admin.payload.response;


import java.time.OffsetDateTime;

public record SpinCostConfigResponse (
     Long id, // id как версия
     Integer costPoints,
     OffsetDateTime createdAt,
     String updatedByEmail,
     String reason
) {}
