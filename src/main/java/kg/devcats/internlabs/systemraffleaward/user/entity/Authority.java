package kg.devcats.internlabs.systemraffleaward.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "authorities")
public class Authority {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Column(name = "name", nullable = false, length = 50)
  private String name;

  @ManyToMany(mappedBy = "authorities", fetch = FetchType.LAZY)
  private Set<Role> roles;

  protected Authority() {
    roles = new HashSet<>();
  }

  public Authority(String name) {
    this.name = name;
    roles = new HashSet<>();
  }
}
