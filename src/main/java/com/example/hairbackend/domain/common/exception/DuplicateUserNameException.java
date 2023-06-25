package com.example.hairbackend.domain.common.exception;

import com.example.hairbackend.domain.common.GlobalHttpException;
import org.springframework.boot.logging.LogLevel;
import org.springframework.http.HttpStatus;

public class DuplicateUserNameException extends GlobalHttpException {
    public DuplicateUserNameException(String message) {
        super(HttpStatus.BAD_REQUEST, message, LogLevel.ERROR);
    }
}