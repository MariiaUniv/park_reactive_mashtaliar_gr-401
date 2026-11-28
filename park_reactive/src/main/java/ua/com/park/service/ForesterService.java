package ua.com.park.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.park.entity.Forester;
import ua.com.park.repository.ForesterRepository;

@Service
@RequiredArgsConstructor
public class ForesterService {
    private final ForesterRepository foresterRepository;

    /** Список лісників з пагінацією: пропустити start, взяти count. */
    public Flux<Forester> list(long start, long count) {
        return foresterRepository.findAll().skip(start).take(count);
    }

    public Flux<Forester> findByZone(String zone) {
        return foresterRepository.findByZone(zone);
    }

    public Mono<Forester> getById(Long id) {
        return foresterRepository.findById(id);
    }

    public Mono<Forester> create(Forester forester) {
        forester.setId(null);                      // id генерує база (bigserial)
        return foresterRepository.save(forester);
    }

    public Mono<Forester> update(Long id, Forester data) {
        return foresterRepository.findById(id)
                .flatMap(existing -> {
                    existing.setFirstName(data.getFirstName());
                    existing.setLastName(data.getLastName());
                    existing.setPhone(data.getPhone());
                    existing.setZone(data.getZone());
                    return foresterRepository.save(existing);
                });
    }

    /** Повертає true, якщо запис знайдено і видалено. */
    public Mono<Boolean> delete(Long id) {
        return foresterRepository.findById(id)
                .flatMap(f -> foresterRepository.delete(f).thenReturn(true))
                .defaultIfEmpty(false);
    }
}
