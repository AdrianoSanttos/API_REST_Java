package com.viasoft.emailapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

// Tratamento global de exceções
@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationException(MethodArgumentNotValidException ex) {
        java.util.List<String> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> {
                    String field = e.getField();
                    String message = e.getDefaultMessage();
                    if (message != null && message.toLowerCase().contains("blank")) {
                        return "O campo '" + field + "' é obrigatório e não pode ser vazio.";
                    } else {
                        return "O campo '" + field + "': " + message;
                    }
                })
                .collect(java.util.stream.Collectors.toList());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(java.util.Collections.singletonMap("erros", errors));
    }
}
