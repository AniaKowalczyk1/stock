package com.example.stock.config;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.example.stock.exception.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<?> nf(Exception e) {
        return ResponseEntity.status(404).body(e.getMessage());
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<?> br(Exception e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}