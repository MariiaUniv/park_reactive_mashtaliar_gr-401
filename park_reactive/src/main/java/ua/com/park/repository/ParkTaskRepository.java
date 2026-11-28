package ua.com.park.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import ua.com.park.entity.ParkTask;

public interface ParkTaskRepository extends ReactiveCrudRepository<ParkTask, Long> {
    /** Усі вказівки, видані конкретному лісникові. */
    Flux<ParkTask> findByForesterId(Long foresterId);
}
