package ua.com.park.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.park.entity.ParkTask;
import ua.com.park.entity.TaskStatus;
import ua.com.park.repository.ParkTaskRepository;

@Service
@RequiredArgsConstructor
public class ParkTaskService {
    private final ParkTaskRepository taskRepository;

    public Flux<ParkTask> list(long start, long count) {
        return taskRepository.findAll().skip(start).take(count);
    }

    public Flux<ParkTask> findByForester(Long foresterId) {
        return taskRepository.findByForesterId(foresterId);
    }

    public Mono<ParkTask> getById(Long id) {
        return taskRepository.findById(id);
    }

    /** Власник видає нову вказівку – вона завжди починається зі статусу ASSIGNED. */
    public Mono<ParkTask> create(ParkTask task) {
        task.setId(null);
        task.setStatus(TaskStatus.ASSIGNED);
        return taskRepository.save(task);
    }

    public Mono<ParkTask> update(Long id, ParkTask data) {
        return taskRepository.findById(id)
                .flatMap(existing -> {
                    existing.setOwnerId(data.getOwnerId());
                    existing.setForesterId(data.getForesterId());
                    existing.setPlantId(data.getPlantId());
                    existing.setAction(data.getAction());
                    existing.setDescription(data.getDescription());
                    existing.setDeadline(data.getDeadline());
                    if (data.getStatus() != null) {
                        existing.setStatus(data.getStatus());
                    }
                    return taskRepository.save(existing);
                });
    }

    public Mono<Boolean> delete(Long id) {
        return taskRepository.findById(id)
                .flatMap(t -> taskRepository.delete(t).thenReturn(true))
                .defaultIfEmpty(false);
    }
}
