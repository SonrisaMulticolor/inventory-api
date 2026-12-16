package com.inventory.api.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationException(
        MethodArgumentNotValidException exception,
        HttpServletRequest request
    ){

        Map<String, String> details = new HashMap<>();

        for(FieldError fieldError : exception.getBindingResult().getFieldErrors()){

            String field = fieldError.getField();
            String message = fieldError.getDefaultMessage();

            details.put(field, message);

        }

        ApiErrorResponse apiErrorResponse = new ApiErrorResponse(
            LocalDateTime.now(), 
            HttpStatus.BAD_REQUEST.value(), 
            HttpStatus.BAD_REQUEST.getReasonPhrase(), 
            "Validation failed", 
            details, 
            request.getRequestURI()
        );

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(apiErrorResponse);

    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiErrorResponse> handleDataIntegrityValidation(
        DataIntegrityViolationException exception,
        HttpServletRequest request
    ){

        Map<String, String> details = new HashMap<>();


        ApiErrorResponse apiErrorResponse = new ApiErrorResponse(
            LocalDateTime.now(), 
            HttpStatus.CONFLICT.value(), 
            HttpStatus.CONFLICT.getReasonPhrase(), 
            "Data integrity constraint violated", 
            details, 
            request.getRequestURI()
        );

        return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(apiErrorResponse);

    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleProductNotFoundException(
        ProductNotFoundException exception,
        HttpServletRequest request
    ){

        Map<String, String> details = new HashMap<>();

        ApiErrorResponse apiErrorResponse = new ApiErrorResponse(
            LocalDateTime.now(),
            HttpStatus.NOT_FOUND.value(), 
            HttpStatus.NOT_FOUND.getReasonPhrase(),
            exception.getMessage(), 
            details, 
            request.getRequestURI()
        );

        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(apiErrorResponse);

    }

}
