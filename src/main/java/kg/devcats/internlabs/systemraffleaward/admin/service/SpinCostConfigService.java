package kg.devcats.internlabs.systemraffleaward.admin.service;

import kg.devcats.internlabs.systemraffleaward.admin.entity.SpinCostConfig;
import kg.devcats.internlabs.systemraffleaward.admin.payload.request.SpinCostConfigRequest;
import kg.devcats.internlabs.systemraffleaward.admin.payload.response.SpinCostConfigResponse;
import kg.devcats.internlabs.systemraffleaward.admin.repository.SpinCostConfigRepository;

import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class SpinCostConfigService {
    private final SpinCostConfigRepository spinCostConfigRepository;

    public int getCostPoints() {
        SpinCostConfig config = getCurrentConfig();
        return config.getCostPoints();
    }

    public SpinCostConfigResponse getCurrentConfigResponse() {
        SpinCostConfig config = getCurrentConfig();// mock данные
        return mapToResponse(config);
    }

    public SpinCostConfigResponse createConfig(SpinCostConfigRequest request){
        // TODO: нужно получить авторизованного пользователя после подключения spring security
        User mockUser = new User();
        mockUser.setEmail("admin@admin.admin");

        SpinCostConfig config = new SpinCostConfig();
        config.setCostPoints(request.getCostPoints());
        config.setCreatedAt(OffsetDateTime.now());
        config.setCreatedBy(mockUser);
        config.setReason(request.getReason());

//        spinCostConfigRepository.save(config);
        return mapToResponse(config);

    }

    private SpinCostConfigResponse mapToResponse(SpinCostConfig config){
        return new SpinCostConfigResponse(
                config.getId(),
                config.getCostPoints(),
                config.getCreatedAt(),
                config.getCreatedBy().getEmail(),
                config.getReason()
        );
    }

    private SpinCostConfig getCurrentConfig(){
        return spinCostConfigRepository.findFirstByOrderByIdDesc()
                .orElseThrow(() -> new IllegalStateException("spin cost config not found"));
    }


}
