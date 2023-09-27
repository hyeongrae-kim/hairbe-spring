package com.example.hairbackend.domain.common.exception;

public class NotFoundFcmTokenException extends RuntimeException {
    public NotFoundFcmTokenException(String message) {
        super(message);
    }
}