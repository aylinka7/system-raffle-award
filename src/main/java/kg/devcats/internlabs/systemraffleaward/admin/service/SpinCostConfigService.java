package kg.devcats.internlabs.systemraffleaward.admin.service;

import kg.devcats.internlabs.systemraffleaward.admin.repository.SpinCostConfigRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SpinCostConfigService {
    private final SpinCostConfigRepository spinCostConfigRepository;

    public int getCostPoints() {
        return spinCostConfigRepository.findFirstByOrderByIdDesc()
                .orElseThrow(() -> new IllegalStateException("spin cost config not found"))
                .getCostPoints();
    }

}
