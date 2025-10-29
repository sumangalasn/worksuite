package com.worksuite.exception;
import org.springframework.web.bind.annotation.RestControllerAdvice; import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.ResponseEntity;
@RestControllerAdvice public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class) public ResponseEntity<?> handle(Exception ex){ return ResponseEntity.badRequest().body(ex.getMessage()); }
}
