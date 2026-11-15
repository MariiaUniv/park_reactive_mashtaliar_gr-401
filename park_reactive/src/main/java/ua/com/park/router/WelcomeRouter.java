package ua.com.park.router;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;
import ua.com.park.handler.WelcomeHandler;

import static org.springframework.web.reactive.function.server.RequestPredicates.accept;

/** Тестовий маршрутизатор (крок 5). */
@Configuration(proxyBeanMethods = false)
public class WelcomeRouter {

    @Bean
    public RouterFunction<ServerResponse> welcomeRoutes(WelcomeHandler handler) {
        return RouterFunctions
                .route(RequestPredicates.GET("/hello").and(accept(MediaType.APPLICATION_JSON)), handler::hello)
                .andRoute(RequestPredicates.GET("/"), handler::home)
                .andRoute(RequestPredicates.GET("/staff"), handler::getForesters);
    }
}
