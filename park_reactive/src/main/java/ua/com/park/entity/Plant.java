package ua.com.park.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/** Рослина, що росте (або буде рости) у парку. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("plant")
public class Plant {
    @Id
    private Long id;
    private String name;                // назва, наприклад "Дуб звичайний"
    private PlantKind kind;             // вид
    private String zone;                // ділянка парку
    private PlantCondition condition;
}
