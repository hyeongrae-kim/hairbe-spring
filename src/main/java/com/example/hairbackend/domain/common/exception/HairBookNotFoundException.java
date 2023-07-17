package com.example.hairbackend.domain.common.exception;

public class HairBookNotFoundException extends RuntimeException{
    public HairBookNotFoundException(String message) {
        super(message);
    }
}
