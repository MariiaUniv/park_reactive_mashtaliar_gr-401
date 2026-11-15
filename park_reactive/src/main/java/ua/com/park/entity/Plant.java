package ua.com.park.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Рослина, що росте (або буде рости) у парку. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Plant {
    private Long id;
    private String name;            // назва, наприклад "Дуб звичайний"
    private PlantKind kind;         // вид
    private String zone;            // ділянка парку
    private PlantCondition condition;
}
