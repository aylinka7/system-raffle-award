package kg.devcats.internlabs.systemraffleaward.prize.dto;

import java.util.UUID;

public record PrizeResponse(
        UUID id,
        String name,
        String description,
        Integer totalLimit,
        Integer issuedCount,
        Boolean isActive
) {}
