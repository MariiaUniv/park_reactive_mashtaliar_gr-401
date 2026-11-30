package ua.com.park.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UserDetailsRepositoryReactiveAuthenticationManager;
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.server.SecurityWebFilterChain;
import ua.com.park.service.UserService;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebFluxSecurity
@EnableReactiveMethodSecurity
public class WebSecurityConfig {
    private final UserService userDetailsService;

    public WebSecurityConfig(UserService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public ReactiveAuthenticationManager authenticationManager() {
        UserDetailsRepositoryReactiveAuthenticationManager authManager =
                new UserDetailsRepositoryReactiveAuthenticationManager(userDetailsService);
        authManager.setPasswordEncoder(passwordEncoder());
        return authManager;
    }

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
        return http.csrf(csrf -> csrf.disable())
                .authorizeExchange(exchange -> exchange
                        // доступно всім, навіть без входу
                        .pathMatchers("/", "/registration").permitAll()
                        // сторінки ролей
                        .pathMatchers("/users").hasRole("User")
                        .pathMatchers("/admin").hasRole("Admin")
                        // тільки власник парку видає і скасовує вказівки та керує лісниками
                        .pathMatchers(HttpMethod.POST, "/api/tasks/**").hasRole("Admin")
                        .pathMatchers(HttpMethod.DELETE, "/api/tasks/**").hasRole("Admin")
                        .pathMatchers(HttpMethod.POST, "/api/foresters/**").hasRole("Admin")
                        .pathMatchers(HttpMethod.PUT, "/api/foresters/**").hasRole("Admin")
                        .pathMatchers(HttpMethod.DELETE, "/api/foresters/**").hasRole("Admin")
                        // усе інше – для будь-якого користувача після входу
                        .anyExchange().authenticated()
                )
                .formLogin(withDefaults())   // вхід через браузер (сторінка /login)
                .httpBasic(withDefaults())   // вхід з Postman (Basic Auth)
                .authenticationManager(authenticationManager())
                .build();
    }
}
