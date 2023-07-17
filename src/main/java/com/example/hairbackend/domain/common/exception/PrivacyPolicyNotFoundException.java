package com.example.hairbackend.domain.common.exception;

public class PrivacyPolicyNotFoundException extends RuntimeException {
    public PrivacyPolicyNotFoundException(String message) {
        super(message);
    }
}
