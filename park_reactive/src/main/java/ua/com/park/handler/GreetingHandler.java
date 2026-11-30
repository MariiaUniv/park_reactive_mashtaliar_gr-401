package ua.com.park.handler;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import ua.com.park.service.UserService;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class GreetingHandler {
    private final UserService userService;

    public Mono<ServerResponse> hello(ServerRequest request) {
        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue("Hello World!"));
    }

    /** /users – сторінка лісника (роль ROLE_User). */
    public Mono<ServerResponse> users(ServerRequest request) {
        return request.principal()
                .flatMap(user -> ServerResponse
                        .ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(BodyInserters.fromValue(Map.of(
                                "page", "User Page – сторінка лісника",
                                "user", user.getName()))));
    }

    /** /admin – сторінка власника парку (роль ROLE_Admin): усі користувачі системи та їхні ролі. */
    public Mono<ServerResponse> admin(ServerRequest request) {
        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(userService.usersWithRoles(), Map.class);
    }
}
