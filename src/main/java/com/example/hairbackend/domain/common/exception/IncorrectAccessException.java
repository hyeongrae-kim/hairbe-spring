package com.example.hairbackend.domain.common.exception;

public class IncorrectAccessException extends RuntimeException{
    public IncorrectAccessException(String message) {
        super(message);
    }
}