package com.java.productservice.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    ResponseEntity<ApiError> notFound(NotFoundException ex) {
        log.info("NOT_FOUND ERROR: {}", ex.getMessage());
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    @ExceptionHandler(ConflictException.class)
    ResponseEntity<ApiError> conflict(ConflictException ex) {
        log.info("CONFLICT ERROR: {}", ex.getMessage());
        return build(HttpStatus.CONFLICT, ex.getMessage(), null);
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<ApiError> other(Exception e) {
        if (e instanceof ErrorResponse er) {
            return build(er.getStatusCode(), e.getMessage(), null);
        }
        log.error("Unexpected error occurred", e);
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error: " + e.getMessage(), null);
    }


    private ResponseEntity<ApiError> build(HttpStatusCode statusCode, String message, Object details) {
        String reason = statusCode instanceof HttpStatus hs ? hs.getReasonPhrase() : statusCode.toString();
        return ResponseEntity.status(statusCode).body(ApiError.of(statusCode.value(), reason, message, details));
    }
}
