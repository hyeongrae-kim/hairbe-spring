package com.example.hairbackend.domain.common.exception;

public class WebClientRequestException extends RuntimeException {
    public WebClientRequestException(String message) {
        super(message);
    }
}