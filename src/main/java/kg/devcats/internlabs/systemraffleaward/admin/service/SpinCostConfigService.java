package kg.devcats.internlabs.systemraffleaward.admin.service;

import kg.devcats.internlabs.systemraffleaward.admin.entity.SpinCostConfig;
import kg.devcats.internlabs.systemraffleaward.admin.exception.SpinCostNotFoundException;
import kg.devcats.internlabs.systemraffleaward.admin.payload.request.SpinCostConfigRequest;
import kg.devcats.internlabs.systemraffleaward.admin.payload.response.SpinCostConfigResponse;
import kg.devcats.internlabs.systemraffleaward.admin.repository.SpinCostConfigRepository;

import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import kg.devcats.internlabs.systemraffleaward.user.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class SpinCostConfigService {
    private final SpinCostConfigRepository spinCostConfigRepository;
    private final UserService userService;

    public Integer getCostPoints() {
        SpinCostConfig config = getCurrentConfig();
        return config.getCostPoints();
    }

    public SpinCostConfigResponse getCurrentConfigResponse() {
        SpinCostConfig config = getCurrentConfig();
        return mapToResponse(config);
    }

    public SpinCostConfigResponse createConfig(SpinCostConfigRequest request){
        User authenticatedUser = userService.getAuthenticatedUser();
        log.info("Creating new spin cost config. costPoints={}, createdBy={}",
                request.costPoints(),
                authenticatedUser.getEmail());

        SpinCostConfig config = new SpinCostConfig();
        config.setCostPoints(request.costPoints());
        config.setCreatedAt(OffsetDateTime.now());
        config.setCreatedBy(authenticatedUser);
        config.setReason(request.reason());

        SpinCostConfig saved = spinCostConfigRepository.save(config);

        log.info("Spin cost config created successfully. id={}, costPoints={}",
                saved.getId(),
                saved.getCostPoints());

        return mapToResponse(saved);

    }

    private SpinCostConfigResponse mapToResponse(SpinCostConfig config){
        return new SpinCostConfigResponse(
                config.getCostPoints(),
                config.getCreatedAt(),
                config.getCreatedBy().getEmail(),
                config.getReason()
        );
    }

    private SpinCostConfig getCurrentConfig(){
        return spinCostConfigRepository.findFirstByOrderByCreatedAtDesc()
                .orElseThrow(() -> {
                    log.warn("Spin cost config not found in database");
                    return new SpinCostNotFoundException();
                });
    }


}
