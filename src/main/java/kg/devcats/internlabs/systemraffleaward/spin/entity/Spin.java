package kg.devcats.internlabs.systemraffleaward.spin.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import kg.devcats.internlabs.systemraffleaward.prize.entity.Prize;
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
@Table(name = "spins")
public class Spin {
    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @NotNull
    @Column(name = "points_cost", nullable = false)
    private Integer pointsCost;

    @Size(max = 16)
    @NotNull
    @Column(name = "status", nullable = false, length = 16)
    private String status;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "prize_id", nullable = false)
    private Prize prize;

    @Size(max = 64)
    @NotNull
    @Column(name = "algorithm", nullable = false, length = 64)
    private String algorithm;

    @Size(max = 255)
    @NotNull
    @Column(name = "seed", nullable = false)
    private String seed;

    @NotNull
    @ColumnDefault("now()")
    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;


}