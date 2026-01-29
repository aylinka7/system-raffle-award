package kg.devcats.internlabs.systemraffleaward.spin.payload;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpinResponse {
    private UUID spinId;
    private UUID userId;
    private String status;
    private UUID prizeId;
    private String prizeName;
    private String failureReason;
    private Integer pointsCost;
    private String createdAt;
}
