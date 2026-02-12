package com.epam.rd.autocode.spring.project.exception;

import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<?> handleNotFound(Locale locale) {

        String message = messageSource.getMessage(
                "error.notfound",
                null,
                locale
        );

        return ResponseEntity.status(404)
                .body(Map.of("error", message));
    }

    @ExceptionHandler(AlreadyExistException.class)
    public ResponseEntity<?> handleAlreadyExist(Locale locale) {

        String message = messageSource.getMessage(
                "error.alreadyexists",
                null,
                locale
        );

        return ResponseEntity.status(409)
                .body(Map.of("error", message));
    }

    @ExceptionHandler(BlockedException.class)
    public ResponseEntity<?> handleBlocked(Locale locale) {

        String message = messageSource.getMessage(
                "error.blocked",
                null,
                locale
        );

        return ResponseEntity.status(403)
                .body(Map.of("error", message));
    }
}
