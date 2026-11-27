package com.java.productservice.exception;

import java.time.Instant;

public record ApiError(
        Instant timestamp,
        Integer statusCode,
        String error,
        String message,
        Object details
) {
    public static ApiError of(
            Integer statusCode,
            String error,
            String message,
            Object details
    ) {
        return new ApiError(Instant.now(), statusCode, error, message, details);
    }

}
