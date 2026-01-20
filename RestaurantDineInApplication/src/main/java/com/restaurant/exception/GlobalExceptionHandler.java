package com.restaurant.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
@RestControllerAdvice
public class GlobalExceptionHandler {
   @ExceptionHandler(RuntimeException.class)
   public ResponseEntity<Map<String, Object>> handleRuntime(RuntimeException ex) {
       if ("INVALID_CREDENTIALS".equals(ex.getMessage())) {
           return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
               Map.of(
                   "error", "Unauthorized",
                   "message", "Invalid username or password",
                   "status", 401
               )
           );
       }
       return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
           Map.of(
               "error", "Internal Server Error",
               "message", ex.getMessage(),
               "status", 500
           )
       );
   }
}