package com.example.hairbackend.domain.common.exception;

public class ServerFileNotFoundException extends RuntimeException {
    public ServerFileNotFoundException(String message) {
        super(message);
    }
}