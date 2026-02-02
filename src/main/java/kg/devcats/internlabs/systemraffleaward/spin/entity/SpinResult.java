package kg.devcats.internlabs.systemraffleaward.spin.entity;

import jakarta.persistence.*;
import kg.devcats.internlabs.systemraffleaward.prize.entity.Prize;

import java.util.UUID;

@Entity
@Table(name = "spin_results")
public class SpinResult {

    @Id
    private UUID id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "spin_id")
    private Spin spin;

    @ManyToOne
    @JoinColumn(name = "prize_id", nullable = true)
    private Prize prize;

    @Column(length = 512)
    private String failureReason;

    @Enumerated(EnumType.STRING)
    private SpinStatus spinStatus;
}
