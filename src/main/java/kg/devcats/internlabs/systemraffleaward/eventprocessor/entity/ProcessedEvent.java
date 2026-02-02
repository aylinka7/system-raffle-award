package kg.devcats.internlabs.systemraffleaward.eventprocessor.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "processed_events")
@NoArgsConstructor
public class ProcessedEvent {
    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Size(max = 255)
    @NotNull
    @Column(name = "type", nullable = false)
    private String type;

    @NotNull
    @Column(name = "points", nullable = false)
    private Integer points;

    @Size(max = 64)
    @NotNull
    @Column(name = "status", nullable = false, length = 64)
    private String status;

    @NotNull
    @Column(name = "processed_at", nullable = false)
    private OffsetDateTime processedAt;

    @Column(name = "canceled_at")
    private OffsetDateTime canceledAt;

    @NotNull
    @ColumnDefault("now()")
    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;


    public ProcessedEvent(UUID uuid,
                          User user,
                          String type,
                          Integer points,
                          String status,
                          OffsetDateTime processedAt,
                          OffsetDateTime canceledAt,
                          OffsetDateTime createdAt) {
        this.id = uuid;
        this.user = user;
        this.type = type;
        this.points = points;
        this.status = status;
        this.processedAt = processedAt;
        this.canceledAt = canceledAt;
        this.createdAt = createdAt;
    }
}