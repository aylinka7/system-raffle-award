package kg.devcats.internlabs.systemraffleaward.participant.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
@Table(name = "point_transactions")
public class PointTransaction {
    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Size(max = 64)
    @NotNull
    @Column(name = "type", nullable = false, length = 64)
    private String type;

    @NotNull
    @Column(name = "points_delta", nullable = false)
    private Integer pointsDelta;

    @NotNull
    @Column(name = "balance_after", nullable = false)
    private Integer balanceAfter;

    @Size(max = 64)
    @NotNull
    @Column(name = "reference_type", nullable = false, length = 64)
    private String referenceType;

    @NotNull
    @Column(name = "reference_id", nullable = false)
    private UUID referenceId;

    @NotNull
    @ColumnDefault("now()")
    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;


}