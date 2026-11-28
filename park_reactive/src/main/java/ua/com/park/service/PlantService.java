package ua.com.park.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.park.entity.Plant;
import ua.com.park.entity.PlantCondition;
import ua.com.park.repository.PlantRepository;

@Service
@RequiredArgsConstructor
public class PlantService {
    private final PlantRepository plantRepository;

    public Flux<Plant> list(long start, long count) {
        return plantRepository.findAll().skip(start).take(count);
    }

    public Flux<Plant> findByCondition(PlantCondition condition) {
        return plantRepository.findByCondition(condition);
    }

    public Mono<Plant> getById(Long id) {
        return plantRepository.findById(id);
    }

    public Mono<Plant> create(Plant plant) {
        plant.setId(null);
        if (plant.getCondition() == null) {
            plant.setCondition(PlantCondition.PLANNED);   // нова рослина – запланована до висадки
        }
        return plantRepository.save(plant);
    }

    public Mono<Plant> update(Long id, Plant data) {
        return plantRepository.findById(id)
                .flatMap(existing -> {
                    existing.setName(data.getName());
                    existing.setKind(data.getKind());
                    existing.setZone(data.getZone());
                    existing.setCondition(data.getCondition());
                    return plantRepository.save(existing);
                });
    }

    public Mono<Boolean> delete(Long id) {
        return plantRepository.findById(id)
                .flatMap(p -> plantRepository.delete(p).thenReturn(true))
                .defaultIfEmpty(false);
    }
}
