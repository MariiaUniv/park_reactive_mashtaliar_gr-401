package ua.com.park.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Лісник — працівник парку, який виконує вказівки власника та звітує про виконання. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Forester {
    private Long id;
    private String firstName;
    private String lastName;
    private String phone;
    /** Ділянка (зона) парку, за яку відповідає лісник. */
    private String zone;
}
