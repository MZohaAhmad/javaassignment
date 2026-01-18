package com.example.ruleengine.web;

import java.time.Instant;

public class ApiError {
    private final String message;
    private final String error;
    private final Instant timestamp;

    public ApiError(String message, String error) {
        this.message = message;
        this.error = error;
        this.timestamp = Instant.now();
    }

    public String getMessage() {
        return message;
    }

    public String getError() {
        return error;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}


