package com.feedbacksystem.student_feedback_system.exception;

import com.feedbacksystem.student_feedback_system.ApiResponse.ResponseModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle validation errors (DTO-level)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseModel<Map<String, String>>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .collect(Collectors.toMap(
                field -> field.getField(),
                field -> field.getDefaultMessage(),
                (existing, replacement) -> existing // If duplicate fields exist
            ));

        return new ResponseEntity<>(
            new ResponseModel<>("Validation failed", false, errors),
            HttpStatus.BAD_REQUEST
        );
    }

   

    // Catch-all (optional)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseModel<String>> handleAllOtherExceptions(Exception ex) {
        return new ResponseEntity<>(
            new ResponseModel<>("An unexpected error occurred: " + ex.getMessage(), false, null),
            HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
