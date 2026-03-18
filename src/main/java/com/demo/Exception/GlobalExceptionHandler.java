package com.demo.Exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class GlobalExceptionHandler {
	// Duplicate email
    @ExceptionHandler(DuplicateRecordException.class)
    public ResponseEntity<Map<String, Object>> handleDuplicate(DuplicateRecordException ex) {
        Map<String, Object> resp = new HashMap<>();
        resp.put("status", "FAILURE");
        resp.put("message", ex.getMessage());
        resp.put("data", null);
        return new ResponseEntity<>(resp, HttpStatus.CONFLICT); // 409
    }

    // Invalid operation (like salary <=0)
    @ExceptionHandler(InvalidOperationException.class)
    public ResponseEntity<Map<String, Object>> handleInvalid(InvalidOperationException ex) {
        Map<String, Object> resp = new HashMap<>();
        resp.put("status", "FAILURE");
        resp.put("message", ex.getMessage());
        resp.put("data", null);
        return new ResponseEntity<>(resp, HttpStatus.BAD_REQUEST); // 400
    }

    // Resource not found (like department not found)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(ResourceNotFoundException ex) {
        Map<String, Object> resp = new HashMap<>();
        resp.put("status", "FAILURE");
        resp.put("message", ex.getMessage());
        resp.put("data", null);
        return new ResponseEntity<>(resp, HttpStatus.NOT_FOUND); // 404
    }

    // Generic Exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleOther(Exception ex) {
        Map<String, Object> resp = new HashMap<>();
        resp.put("status", "FAILURE");
        resp.put("message", ex.getMessage());
        resp.put("data", null);
        return new ResponseEntity<>(resp, HttpStatus.INTERNAL_SERVER_ERROR); // 500
    }
}

