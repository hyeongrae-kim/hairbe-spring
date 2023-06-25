package com.example.hairbackend.domain.common.exception;

import com.example.hairbackend.domain.common.GlobalHttpException;
import org.springframework.boot.logging.LogLevel;
import org.springframework.http.HttpStatus;

public class ServerFileNotFoundException extends GlobalHttpException {
    public ServerFileNotFoundException(String message) {
        super(HttpStatus.NOT_FOUND, message, LogLevel.ERROR);
    }
}