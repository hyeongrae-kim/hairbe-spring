package com.example.hairbackend.domain.common.exception;

public class PartReportNotFoundException extends RuntimeException {
    public PartReportNotFoundException(String message) {
        super(message);
    }
}