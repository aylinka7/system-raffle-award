package kg.devcats.internlabs.systemraffleaward.participant.service;

import jakarta.transaction.Transactional;
import kg.devcats.internlabs.systemraffleaward.participant.api.ParticipantService;
import kg.devcats.internlabs.systemraffleaward.participant.dto.EventOccurredDto;
import kg.devcats.internlabs.systemraffleaward.participant.entity.ParticipantDetail;
import kg.devcats.internlabs.systemraffleaward.participant.entity.PointTransaction;
import kg.devcats.internlabs.systemraffleaward.participant.repository.ParticipantDetailsRepository;
import kg.devcats.internlabs.systemraffleaward.participant.repository.PointTransactionRepository;
import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import kg.devcats.internlabs.systemraffleaward.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ParticipantServiceImpl implements ParticipantService {

    private final ParticipantDetailsRepository participantRepo;
    private final UserRepository userRepo;
    private final PointTransactionRepository transactionRepo;

    @Transactional
    @Override
    public boolean addScoresToParticipant(EventOccurredDto event) {
        // 1. check if participant exists in system
        ParticipantDetail participant =
                participantRepo.findById(event.userId())
                        .orElse(null);

        if (participant == null) {
            return false;}
        // 2. add points to participant
        int newBalance = participant.getBalance() + event.points();
        participant.setBalance(newBalance);

        participantRepo.save(participant);

        // 4. write a transaction and find the user
        Optional<User> foundUser = userRepo.findById(event.userId());
        User user;
        if (foundUser.isPresent()) {
            user = foundUser.get();
        } else {
            return false;
        }
        PointTransaction tx = new PointTransaction();
        tx.setId(UUID.randomUUID());
        tx.setUser(user);
        tx.setType("ADD_POINTS");
        tx.setPointsDelta(event.points());
        tx.setBalanceAfter(newBalance);
        tx.setReferenceType("EVENT");
        tx.setReferenceId(event.eventId());
        tx.setCreatedAt(OffsetDateTime.now());

        transactionRepo.save(tx);
        return true;

    }
}
