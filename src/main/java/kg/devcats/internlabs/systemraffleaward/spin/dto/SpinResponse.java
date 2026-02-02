package kg.devcats.internlabs.systemraffleaward.spin.dto;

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
    private SpinResponseStatus status;
    private UUID prizeId;
    private String prizeName;
    private Integer pointsCost;
    private String createdAt;
    private String failureReason;

    public boolean isSuccessful() {
        return status == SpinResponseStatus.SUCCESS;
    }

    public boolean isProcessed() {
        return status == SpinResponseStatus.SUCCESS || status == SpinResponseStatus.FAILED;
    }
}