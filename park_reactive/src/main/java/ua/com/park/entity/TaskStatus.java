package ua.com.park.entity;

/** Життєвий цикл вказівки. */
public enum TaskStatus {
    ASSIGNED,   // видана власником
    REPORTED,   // лісник відзвітував
    CONFIRMED   // власник підтвердив виконання
}
