package kg.devcats.internlabs.systemraffleaward.participant.service;

import jakarta.transaction.Transactional;
import kg.devcats.internlabs.systemraffleaward.eventprocessor.entity.ProcessedEvent;
import kg.devcats.internlabs.systemraffleaward.eventprocessor.repository.ProcessedEventRepository;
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
public class ParticipantService {

    private final ParticipantDetailsRepository participantRepo;
    private final ProcessedEventRepository processedEventRepo;
    private final PointTransactionRepository transactionRepo;
    private final UserRepository userRepo;

    @Transactional
    public void process(EventOccurredDto event) {

        // 1. Idempotency (processed before?)
        if (processedEventRepo.existsById(event.eventId())) {
            return; // Event ignored
        }

        // 2. Member verification
        ParticipantDetail participant =
                participantRepo.findById(event.userId())
                        .orElse(null);

        if (participant == null) {
            return; // Event ignored
        }

        // 3. Updating the balance
        int newBalance = participant.getBalance() + event.points();
        participant.setBalance(newBalance);
        participantRepo.save(participant);

        // 4. We write a transaction and find the user
        Optional<User> foundUser = userRepo.findById(event.userId());
        User user;
        if (foundUser.isPresent()) {
            user = foundUser.get();
        } else {
            return;
        }
        PointTransaction tx = new PointTransaction();
        tx.setId(UUID.randomUUID());
        tx.setUser(user);
        tx.setType("ADD_POINTS");
        tx.setPointsDelta(event.points());
        tx.setBalanceAfter(newBalance);
        tx.setReferenceType("EVENT");
        tx.setReferenceId(event.eventId());

        transactionRepo.save(tx);

        // 5. Mark the event as processed
        processedEventRepo.save(
                new ProcessedEvent(
                        event.eventId(),        // uuid;
                        user,                   // user;
                        event.type(),           // type;
                        event.points(),         // points;
                        "PROCESSED",            // status;
                        OffsetDateTime.now(),   // processedAt;
                        null,                   // canceledAt;
                        OffsetDateTime.now()    // createdAt;
                )
        );
    }
}
