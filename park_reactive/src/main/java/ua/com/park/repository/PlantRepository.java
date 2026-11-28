package ua.com.park.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import ua.com.park.entity.PlantCondition;
import ua.com.park.entity.Plant;

public interface PlantRepository extends ReactiveCrudRepository<Plant, Long> {
    /** Рослини у певному стані (наприклад, усі хворі – SICK). */
    Flux<Plant> findByCondition(PlantCondition condition);
}
