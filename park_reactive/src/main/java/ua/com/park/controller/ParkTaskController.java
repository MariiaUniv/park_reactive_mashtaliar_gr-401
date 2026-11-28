package ua.com.park.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import ua.com.park.entity.ParkTask;
import ua.com.park.service.ParkTaskService;

/** CRUD-операції для сутності ParkTask: вказівки власника лісникам. */
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class ParkTaskController {
    private final ParkTaskService service;

    /** GET /api/tasks?start=0&count=10 – список з пагінацією. */
    @GetMapping
    public Flux<ParkTask> list(
            @RequestParam(defaultValue = "0") Long start,
            @RequestParam(defaultValue = "10") Long count) {
        return service.list(start, count);
    }

    /** GET /api/tasks/forester/{foresterId} – вказівки конкретного лісника. */
    @GetMapping("/forester/{foresterId}")
    public Flux<ParkTask> byForester(@PathVariable Long foresterId) {
        return service.findByForester(foresterId);
    }

    /** GET /api/tasks/{id} – один запис; 404, якщо не знайдено. */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<ParkTask>> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    /** POST /api/tasks – створити новий запис. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ParkTask> create(@RequestBody ParkTask task) {
        return service.create(task);
    }

    /** PUT /api/tasks/{id} – оновити запис. */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<ParkTask>> update(@PathVariable Long id, @RequestBody ParkTask task) {
        return service.update(id, task)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    /** DELETE /api/tasks/{id} – видалити запис (204 – видалено, 404 – не знайдено). */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> delete(@PathVariable Long id) {
        return service.delete(id)
                .map(deleted -> deleted
                        ? ResponseEntity.noContent().<Void>build()
                        : ResponseEntity.notFound().<Void>build());
    }
}
