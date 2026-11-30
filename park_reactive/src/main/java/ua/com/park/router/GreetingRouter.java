package ua.com.park.router;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.*;
import ua.com.park.handler.GreetingHandler;

import static org.springframework.web.reactive.function.server.RequestPredicates.accept;

/** Маршрути сторінок ролей. Маршрут "/" уже обробляє WelcomeRouter з лабораторної №2. */
@Configuration(proxyBeanMethods = false)
public class GreetingRouter {
    @Bean
    public RouterFunction<ServerResponse> route(GreetingHandler greetingHandler) {
        RequestPredicate accept = accept(MediaType.APPLICATION_JSON);
        return RouterFunctions
                .route(RequestPredicates.GET("/greeting"), greetingHandler::hello)
                .andRoute(RequestPredicates.GET("/users").and(accept), greetingHandler::users)
                .andRoute(RequestPredicates.GET("/admin"), greetingHandler::admin);
    }
}
