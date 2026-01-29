package kg.devcats.internlabs.systemraffleaward.prize.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "prizes")
public class Prize {
    @Id
    @GeneratedValue
    @Column(name = "id", nullable = false)
    private UUID id;

    @Size(max = 255)
    @NotBlank
    @Column(name = "name", nullable = false)
    private String name;

    @Size(max = 1024)
    @NotBlank
    @Column(name = "description", nullable = false, length = 1024)
    private String description;

    @NotNull
    @Min(1)
    @Column(name = "total_limit", nullable = false)
    private Integer totalLimit;

    @NotNull
    @ColumnDefault("0")
    @Min(0)
    @Column(name = "issued_count", nullable = false)
    private Integer issuedCount = 0;

    @NotNull
    @ColumnDefault("true")
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @NotNull
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @NotNull
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;


}