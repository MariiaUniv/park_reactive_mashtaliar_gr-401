package ua.com.park.repository;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import ua.com.park.entity.Role;

@Repository
public interface RoleRepository extends ReactiveCrudRepository<Role, Long> {
    @Query("SELECT * FROM roles WHERE id = :id")
    Mono<Role> findById(Long id);

    /** Пошук ролі за назвою – потрібен під час реєстрації (нові користувачі отримують ROLE_User). */
    @Query("SELECT * FROM roles WHERE name = :name")
    Mono<Role> findByName(String name);
}
