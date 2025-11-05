package com.aldisued.iot.monitoring.controller;

import com.aldisued.iot.monitoring.exception.SensorAlreadyExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(SensorAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> handleSensorAlreadyExists(SensorAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("error", ex.getMessage()));
    }
}
