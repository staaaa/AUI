package com.aui.category.exceptionHandlers;

import lombok.Getter;
import java.time.Instant;

@Getter
public class ApiError{
    int status;
    String error;
    String message;
    Instant timestamp;
    String path;

    public ApiError(int status, String error, String message, String path) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.timestamp = Instant.now();
        this.path = path;
    }
}
