package ua.com.park.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/** Звіт лісника про виконання вказівки + підтвердження власника. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkReport {
    private Long id;
    private Long taskId;
    private Long foresterId;
    private String text;
    private LocalDateTime reportedAt;

    private boolean confirmed;          // чи підтвердив власник
    private String ownerComment;
    private LocalDateTime confirmedAt;
}
