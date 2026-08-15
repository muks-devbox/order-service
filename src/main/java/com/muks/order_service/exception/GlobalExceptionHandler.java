package com.muks.order_service.exception;

import com.muks.order_service.dto.ApiError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationException(
            MethodArgumentNotValidException argumentNotValidException, HttpServletRequest request){

        Map<String, String> fieldErrors = new LinkedHashMap<>();

        argumentNotValidException.getBindingResult()
                .getFieldErrors()
                .forEach( fieldError ->
                    fieldErrors.put(
                            fieldError.getField(), fieldError.getDefaultMessage()));

        ApiError apiError = new ApiError(Instant.now(), HttpStatus.BAD_REQUEST.value(),
                "Validation Failed", fieldErrors, request.getRequestURI());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ApiError> handlerOrderNotFound(
            OrderNotFoundException exception, HttpServletRequest request){

        ApiError apiError = new ApiError(Instant.now(), HttpStatus.NOT_FOUND.value(),
                exception.getMessage(), Map.of(), request.getRequestURI());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);

    }

}
