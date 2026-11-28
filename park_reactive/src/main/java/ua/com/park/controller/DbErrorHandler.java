package ua.com.park.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

/**
 * Перехоплює порушення обмежень БД (FOREIGN KEY, CHECK, NOT NULL)
 * і повертає зрозумілу відповідь 409 замість 500.
 * Наприклад: видалити лісника, у якого є вказівки, або створити вказівку для неіснуючого лісника.
 */
@RestControllerAdvice
public class DbErrorHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> onConstraintViolation(DataIntegrityViolationException e) {
        String cause = e.getMostSpecificCause().getMessage();
        return Map.of(
                "error", "Порушено обмеження бази даних",
                "details", cause == null ? "" : cause);
    }
}
