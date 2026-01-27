package kg.devcats.internlabs.systemraffleaward.user.repository;

import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
