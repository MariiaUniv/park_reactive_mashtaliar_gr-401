package ua.com.park.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import ua.com.park.service.UserService;

/** Реєстрація нових користувачів: форма (FreeMarker) і обробка її надсилання. */
@Controller
@RequiredArgsConstructor
public class RegistrationController {
    private final UserService userService;

    /** GET /registration – показати форму. */
    @GetMapping("/registration")
    public Mono<String> registrationPage() {
        return Mono.just("registration");
    }

    /** POST /registration – створити користувача з роллю ROLE_User і перейти на сторінку входу. */
    @PostMapping("/registration")
    public Mono<String> register(ServerWebExchange exchange, Model model) {
        return exchange.getFormData().flatMap(form -> {
            String username = form.getFirst("username");
            String password = form.getFirst("password");
            return userService.register(username, password)
                    .thenReturn("redirect:/login")
                    .onErrorResume(IllegalArgumentException.class, e -> {
                        model.addAttribute("error", e.getMessage());
                        model.addAttribute("username", username == null ? "" : username);
                        return Mono.just("registration");
                    });
        });
    }
}
