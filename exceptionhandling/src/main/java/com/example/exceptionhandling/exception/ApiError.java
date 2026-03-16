package com.example.exceptionhandling.exception;

import java.time.LocalDateTime;

public class ApiError {
    private final int status;
    private final String message;
    private final String error;
    private final String path;
    private final String timestamp;

    public ApiError(int status, String message, String error, String path) {
        this(status, message, error, path, LocalDateTime.now().toString());
    }

    public ApiError(int status, String message, String error, String path, String timestamp) {
        this.status = status;
        this.message = message;
        this.error = error;
        this.path = path;
        this.timestamp = timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getError() {
        return error;
    }

    public String getPath() {
        return path;
    }

    public String getTimestamp() {
        return timestamp;
    }
}
