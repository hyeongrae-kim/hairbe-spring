package com.example.hairbackend.domain.common;

import lombok.Getter;
import org.springframework.boot.logging.LogLevel;
import org.springframework.http.HttpStatus;

@Getter
public abstract class GlobalHttpException extends RuntimeException {

    private final HttpStatus status;
    private final String message;
    private final LogLevel logLevel;

    public GlobalHttpException(HttpStatus status, String message, LogLevel logLevel) {
        super(message);
        this.status = status;
        this.message = message;
        this.logLevel = logLevel;
    }

}