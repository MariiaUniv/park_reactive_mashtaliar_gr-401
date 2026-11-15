package ua.com.park.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Тестова сутність для перевірки роботи маршрутів (крок 3). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WelcomeMessage {
    private String message;
}
