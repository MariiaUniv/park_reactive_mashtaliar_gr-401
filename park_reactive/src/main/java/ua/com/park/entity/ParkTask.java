package ua.com.park.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

/** Вказівка власника лісникові щодо певної рослини. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("park_task")
public class ParkTask {
    @Id
    private Long id;
    private Long ownerId;
    private Long foresterId;
    private Long plantId;
    private ActionType action;
    private String description;
    private LocalDate deadline;
    private TaskStatus status;
}
