package ua.com.park.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import ua.com.park.entity.Forester;

@RestController
public class ParkController {

    @GetMapping("/foresters")
    public Flux<Forester> getForesters() {
        return Flux.just(
                        new Forester(1L, "Іван", "Петренко", "+380501112233", "Північна"),
                        new Forester(2L, "Марія", "Шевчук", "+380677778899", "Південна"),
                        new Forester(3L, "Степан", "Бондар", "+380931234567", "Центральна")
                )
                .skip(0)
                .take(2);
    }
}
