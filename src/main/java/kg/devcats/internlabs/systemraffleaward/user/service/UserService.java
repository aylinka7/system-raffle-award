package kg.devcats.internlabs.systemraffleaward.user.service;

import kg.devcats.internlabs.systemraffleaward.user.entity.User;
import kg.devcats.internlabs.systemraffleaward.user.exception.UnauthorizedException;
import kg.devcats.internlabs.systemraffleaward.user.exception.UserNotFoundException;
import kg.devcats.internlabs.systemraffleaward.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User getUserById(UUID id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    public User getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            throw new UnauthorizedException("No authenticated user");
        }

        UUID id = UUID.fromString(auth.getName());
        return getUserById(id);
    }
}
