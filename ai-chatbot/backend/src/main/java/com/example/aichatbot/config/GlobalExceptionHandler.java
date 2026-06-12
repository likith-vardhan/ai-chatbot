package com.example.aichatbot.config;

import com.example.aichatbot.dto.ChatResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Centralized exception handling for all REST controllers.
 * Ensures that validation errors and unexpected failures (e.g. OpenAI API
 * errors, network issues) return a consistent JSON structure to the frontend.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles request body validation failures (e.g. blank "message" field).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ChatResponse> handleValidationException(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .orElse("Invalid request");

        return ResponseEntity.badRequest().body(ChatResponse.text("error", message));
    }

    /**
     * Handles any other unexpected exception, including failures originating
     * from the OpenAI API (e.g. invalid API key, rate limits, network errors).
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ChatResponse> handleGenericException(Exception ex) {
        String message = "An error occurred while processing your request: " + ex.getMessage();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ChatResponse.text("error", message));
    }
}
