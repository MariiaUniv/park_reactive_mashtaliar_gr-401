package ua.com.park.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/** Вказівка власника лісникові щодо певної рослини. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParkTask {
    private Long id;
    private Long ownerId;
    private Long foresterId;
    private Long plantId;
    private ActionType action;
    private String description;
    private LocalDate deadline;
    private TaskStatus status;
}
