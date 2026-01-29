package kg.devcats.internlabs.systemraffleaward.spin.service;


import jakarta.transaction.Transactional;
import kg.devcats.internlabs.systemraffleaward.participant.entity.ParticipantDetail;
import kg.devcats.internlabs.systemraffleaward.participant.repository.ParticipantDetailsRepository;
import kg.devcats.internlabs.systemraffleaward.spin.dto.SpinDto;
import kg.devcats.internlabs.systemraffleaward.spin.entity.Spin;
import kg.devcats.internlabs.systemraffleaward.spin.payload.CreateSpinRequest;
import kg.devcats.internlabs.systemraffleaward.spin.repository.SpinRepository;
import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import kg.devcats.internlabs.systemraffleaward.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SpinService {


    private final ParticipantDetailsRepository participantDetailsRepository;
    private final UserRepository userRepository;
    private final SpinRepository spinRepository;

    private final Integer spinCost = 100;
    private static final String DEFAULT_ALGORITHM = "DEFAULT_ALGORITHM";

    @Transactional
    public SpinDto processSpinRequest(CreateSpinRequest request) {
        UUID user_id = request.getUserId();

        ParticipantDetail participant = participantDetailsRepository.findById(user_id)
                .orElseThrow(() -> new IllegalArgumentException("User is not a participant"));

        int currentBalance = participant.getBalance();


        if (currentBalance < spinCost) {
            return new SpinDto(
                    "NOT ENOUGH BALANCE",
                    spinCost,
                    currentBalance,
                    null
            );
        }


        User user = userRepository.findById(user_id).orElseThrow(() -> new IllegalArgumentException("No user found"));

        Spin spin = new Spin();
        spin.setId(UUID.randomUUID());
        spin.setUser(user);
        spin.setPointsCost(spinCost);
        spin.setAlgorithm(DEFAULT_ALGORITHM);
        spin.setSeed(generateSeed());
        spin.setCreatedAt(OffsetDateTime.now());

        spinRepository.save(spin);

        return new SpinDto(
                "ELIGIBLE",
                spinCost,
                currentBalance,
                spin.getId().toString()

        );



    }

    private String generateSeed() {
        return UUID.randomUUID().toString() + "-" + System.currentTimeMillis();
    }


}
