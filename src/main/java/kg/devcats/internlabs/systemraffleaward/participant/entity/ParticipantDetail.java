package kg.devcats.internlabs.systemraffleaward.participant.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "participant_details")
public class ParticipantDetail {
    @Id
    @Column(name = "user_id", nullable = false)
    private UUID id;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "user_id", nullable = false)
    private User users;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "balance", nullable = false)
    private Integer balance;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "spins_count", nullable = false)
    private Integer spinsCount;

    @Column(name = "last_spin_at")
    private OffsetDateTime lastSpinAt;


}