package kg.devcats.internlabs.systemraffleaward.admin.api;

import jakarta.validation.Valid;
import kg.devcats.internlabs.systemraffleaward.admin.payload.request.SpinCostConfigRequest;
import kg.devcats.internlabs.systemraffleaward.admin.payload.response.SpinCostConfigResponse;
import kg.devcats.internlabs.systemraffleaward.admin.service.SpinCostConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/admin/spin-cost-configs")
@RequiredArgsConstructor
public class SpinCostConfigController {
    private final SpinCostConfigService spinCostConfigService;

    @GetMapping("/current")
    public ResponseEntity<SpinCostConfigResponse> getCurrentConfig(){
        SpinCostConfigResponse response = spinCostConfigService.getCurrentConfigResponse();
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<SpinCostConfigResponse> create(@Valid @RequestBody SpinCostConfigRequest request) {
        SpinCostConfigResponse response = spinCostConfigService.createConfig(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }


}
