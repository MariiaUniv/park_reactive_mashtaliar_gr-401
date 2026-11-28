package ua.com.park.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import ua.com.park.entity.Forester;
import ua.com.park.service.ForesterService;

/** CRUD-операції для сутності Forester: лісники парку. */
@RestController
@RequestMapping("/api/foresters")
@RequiredArgsConstructor
public class ForesterController {
    private final ForesterService service;

    /** GET /api/foresters?start=0&count=10 – список з пагінацією. */
    @GetMapping
    public Flux<Forester> list(
            @RequestParam(defaultValue = "0") Long start,
            @RequestParam(defaultValue = "10") Long count) {
        return service.list(start, count);
    }

    /** GET /api/foresters/zone/{zone} – лісники певної ділянки. */
    @GetMapping("/zone/{zone}")
    public Flux<Forester> byZone(@PathVariable String zone) {
        return service.findByZone(zone);
    }

    /** GET /api/foresters/{id} – один запис; 404, якщо не знайдено. */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<Forester>> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    /** POST /api/foresters – створити новий запис. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Forester> create(@RequestBody Forester forester) {
        return service.create(forester);
    }

    /** PUT /api/foresters/{id} – оновити запис. */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<Forester>> update(@PathVariable Long id, @RequestBody Forester forester) {
        return service.update(id, forester)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    /** DELETE /api/foresters/{id} – видалити запис (204 – видалено, 404 – не знайдено). */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> delete(@PathVariable Long id) {
        return service.delete(id)
                .map(deleted -> deleted
                        ? ResponseEntity.noContent().<Void>build()
                        : ResponseEntity.notFound().<Void>build());
    }
}
