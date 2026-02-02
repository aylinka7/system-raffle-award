package kg.devcats.internlabs.systemraffleaward.admin.entity;

import jakarta.persistence.*;

import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "spin_cost_configs")
public class SpinCostConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cost_points", nullable = false)
    private Integer costPoints;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "created_by",
            nullable = false,
            foreignKey = @ForeignKey(name = "spin_configs_created_by_fk")
    )
    private User createdBy;

    @Column(name = "reason", length = 512)
    private String reason;

}
