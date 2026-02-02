package kg.devcats.internlabs.systemraffleaward.prize.service;

import kg.devcats.internlabs.systemraffleaward.prize.dto.PrizeCreateRequest;
import kg.devcats.internlabs.systemraffleaward.prize.dto.PrizeResponse;
import kg.devcats.internlabs.systemraffleaward.prize.entity.Prize;
import kg.devcats.internlabs.systemraffleaward.prize.repository.PrizeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PrizeService {

  private final PrizeRepository prizeRepository;

  @Transactional
  public PrizeResponse createPrize(PrizeCreateRequest request) {
    Prize prize = new Prize();
    prize.setName(request.getName());
    prize.setDescription(request.getDescription());
    prize.setTotalLimit(request.getTotalLimit());

    Prize saved = prizeRepository.save(prize);
    return mapToResponse(saved);
  }

  public List<PrizeResponse> getActivePrizes() {
    return prizeRepository.findAllByIsActiveTrue()
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
  }

  @Transactional
  public boolean issuePrize(UUID prizeId) {
    Optional<Prize> prizeOpt = prizeRepository.findByIdAndIsActiveTrue(prizeId);
    if (prizeOpt.isEmpty()) {
      return false;
    }

    Prize prize = prizeOpt.get();

    if (prize.getIssuedCount() >= prize.getTotalLimit()) {
      prize.setIsActive(false);
      prizeRepository.save(prize);
      return false;
    }

    prize.setIssuedCount(prize.getIssuedCount() + 1);

    if (prize.getIssuedCount().equals(prize.getTotalLimit())) {
      prize.setIsActive(false);
    }

    prizeRepository.save(prize);
    return true;
  }

  private PrizeResponse mapToResponse(Prize prize) {
    return new PrizeResponse(
            prize.getId(),
            prize.getName(),
            prize.getDescription(),
            prize.getTotalLimit(),
            prize.getIssuedCount(),
            prize.getIsActive()
    );
  }
}