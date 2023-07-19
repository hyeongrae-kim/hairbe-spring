package com.example.hairbackend.domain.common.exception;

public class FaceAnalysisNotFoundException extends RuntimeException {
    public FaceAnalysisNotFoundException(String message) {
        super(message);
    }
}