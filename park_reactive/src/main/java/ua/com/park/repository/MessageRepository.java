package ua.com.park.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import ua.com.park.entity.Message;

public interface MessageRepository extends ReactiveCrudRepository<Message, Long> {
}
