package ua.com.park.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.park.entity.RolesHasUsers;
import ua.com.park.entity.User;
import ua.com.park.repository.RoleRepository;
import ua.com.park.repository.RolesHasUsersRepository;
import ua.com.park.repository.UserRepository;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserService implements ReactiveUserDetailsService {
    /** Роль, яку отримує кожен новий користувач (лісник). */
    public static final String DEFAULT_ROLE = "ROLE_User";

    private final UserRepository userRepository;
    private final RolesHasUsersRepository rolesHasUsersRepository;
    private final RoleRepository roleRepository;

    public Flux<GrantedAuthority> getAuthorities(Long userId) {
        return rolesHasUsersRepository.findRoleIdsByUserId(userId)
                .flatMap(roleId -> roleRepository.findById(roleId))
                .map(role -> role).cast(GrantedAuthority.class);
    }

    @Override
    public Mono<UserDetails> findByUsername(String username) {
        return userRepository.findByUsername(username)
                .flatMap(user ->
                        getAuthorities(user.getId())
                                .collectList()
                                .map(authorities -> {
                                    user.setAuthorities(new HashSet<>(authorities));
                                    return user;
                                })
                );
    }

    /**
     * Реєстрація нового користувача: перевірка даних, збереження в users
     * і призначення ролі ROLE_User через таблицю roles_has_users.
     */
    public Mono<User> register(String username, String password) {
        String name = username == null ? "" : username.trim();
        if (name.length() < 3) {
            return Mono.error(new IllegalArgumentException("Логін має містити щонайменше 3 символи"));
        }
        if (password == null || password.length() < 4) {
            return Mono.error(new IllegalArgumentException("Пароль має містити щонайменше 4 символи"));
        }
        return userRepository.findByUsername(name)
                .flatMap(existing -> Mono.<User>error(
                        new IllegalArgumentException("Користувач з логіном «" + name + "» вже існує")))
                .switchIfEmpty(Mono.defer(() ->
                        userRepository.save(new User(null, name, password))
                                .flatMap(saved -> roleRepository.findByName(DEFAULT_ROLE)
                                        .flatMap(role -> rolesHasUsersRepository.save(
                                                new RolesHasUsers(null, role.getId(), saved.getId())))
                                        .thenReturn(saved))));
    }

    /** Список користувачів з їхніми ролями (без паролів) – для сторінки власника /admin. */
    public Flux<Map<String, Object>> usersWithRoles() {
        return userRepository.findAll()
                .flatMap(user -> getAuthorities(user.getId())
                        .map(GrantedAuthority::getAuthority)
                        .collectList()
                        .map(roles -> {
                            Map<String, Object> info = new LinkedHashMap<>();
                            info.put("id", user.getId());
                            info.put("username", user.getUsername());
                            info.put("roles", roles);
                            return info;
                        }));
    }
}
