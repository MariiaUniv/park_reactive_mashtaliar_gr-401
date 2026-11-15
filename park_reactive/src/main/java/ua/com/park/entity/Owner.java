package ua.com.park.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Власник парку — дає вказівки лісникам та підтверджує виконання робіт. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Owner {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
