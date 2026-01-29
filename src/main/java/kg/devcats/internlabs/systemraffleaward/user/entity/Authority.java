package kg.devcats.internlabs.systemraffleaward.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "authorities")
public class Authority {
  @Id
  private Integer id;

  @Column(name = "name", nullable = false, length = 50)
  private String name;

  @ManyToMany(mappedBy = "authorities", fetch = FetchType.LAZY)
  private Set<Role> roles;

  public Authority(Integer id, String name) {
    this.id = id;
    this.name = name;
    roles = new HashSet<>();
  }
}
