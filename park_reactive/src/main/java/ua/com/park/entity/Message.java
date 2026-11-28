package ua.com.park.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

/** Тестова сутність для таблиці message (міграція V1). */
@Data
@NoArgsConstructor
public class Message {
    @Id
    private Long id;
    private String data;

    public Message(String data) {
        this.data = data;
    }
}
