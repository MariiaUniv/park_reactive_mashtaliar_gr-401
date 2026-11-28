package ua.com.park.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import ua.com.park.entity.Forester;

public interface ForesterRepository extends ReactiveCrudRepository<Forester, Long> {
    /** Лісники, закріплені за ділянкою парку. */
    Flux<Forester> findByZone(String zone);
}
