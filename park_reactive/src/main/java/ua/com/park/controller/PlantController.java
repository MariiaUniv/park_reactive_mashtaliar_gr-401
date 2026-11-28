package ua.com.park.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.park.entity.PlantCondition;
import ua.com.park.entity.Plant;
import ua.com.park.service.PlantService;

/** CRUD-операції для сутності Plant: рослини парку. */
@RestController
@RequestMapping("/api/plants")
@RequiredArgsConstructor
public class PlantController {
    private final PlantService service;

    /** GET /api/plants?start=0&count=10 – список з пагінацією. */
    @GetMapping
    public Flux<Plant> list(
            @RequestParam(defaultValue = "0") Long start,
            @RequestParam(defaultValue = "10") Long count) {
        return service.list(start, count);
    }

    /** GET /api/plants/condition/{condition} – рослини у певному стані (напр. SICK). */
    @GetMapping("/condition/{condition}")
    public Flux<Plant> byCondition(@PathVariable PlantCondition condition) {
        return service.findByCondition(condition);
    }

    /** GET /api/plants/{id} – один запис; 404, якщо не знайдено. */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<Plant>> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    /** POST /api/plants – створити новий запис. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Plant> create(@RequestBody Plant plant) {
        return service.create(plant);
    }

    /** PUT /api/plants/{id} – оновити запис. */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<Plant>> update(@PathVariable Long id, @RequestBody Plant plant) {
        return service.update(id, plant)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    /** DELETE /api/plants/{id} – видалити запис (204 – видалено, 404 – не знайдено). */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> delete(@PathVariable Long id) {
        return service.delete(id)
                .map(deleted -> deleted
                        ? ResponseEntity.noContent().<Void>build()
                        : ResponseEntity.notFound().<Void>build());
    }
}
