package ua.com.park.handler;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.park.entity.Forester;
import ua.com.park.entity.WelcomeMessage;

/** Тестовий обробник (крок 4): перевірка, що реактивні маршрути працюють. */
@Component
public class WelcomeHandler {

    public Mono<ServerResponse> hello(ServerRequest request) {
        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(new WelcomeMessage("Вітаємо у системі «Парк»!")));
    }

    public Mono<ServerResponse> home(ServerRequest request) {
        return ServerResponse
                .ok()
                .contentType(new MediaType("text", "plain", java.nio.charset.StandardCharsets.UTF_8))
                .body(BodyInserters.fromValue("Головна сторінка системи Парк"));
    }

    /** /staff?start=1  — повертає не більше 2 лісників, починаючи з позиції start. */
    public Mono<ServerResponse> getForesters(ServerRequest request) {
        String start = request.queryParam("start").orElse("0");

        Flux<Forester> foresters = Flux.just(
                        new Forester(1L, "Іван", "Петренко", "+380501112233", "Північна"),
                        new Forester(2L, "Марія", "Шевчук", "+380677778899", "Південна"),
                        new Forester(3L, "Степан", "Бондар", "+380931234567", "Центральна")
                )
                .skip(Long.parseLong(start))
                .take(2);

        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(foresters, Forester.class);
    }
}
