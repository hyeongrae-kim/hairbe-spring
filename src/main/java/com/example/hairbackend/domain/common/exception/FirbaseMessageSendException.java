package com.example.hairbackend.domain.common.exception;

public class FirbaseMessageSendException extends RuntimeException {
    public FirbaseMessageSendException(String message) {
        super(message);
    }
}