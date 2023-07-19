package com.example.hairbackend.presentation.common.exception;

import com.example.hairbackend.domain.common.exception.*;
import com.example.hairbackend.presentation.common.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(DuplicateUserNameException.class)
    public ApiResponse<Object> handler(DuplicateUserNameException e) {
        return ApiResponse.fail("U001", e.getMessage());
    }
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(UserNotFoundException.class)
    public ApiResponse<Object> handler(UserNotFoundException e) {
        return ApiResponse.fail("U002", e.getMessage());
    }
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(FaceAnalysisNotFoundException.class)
    public ApiResponse<Object> handler(FaceAnalysisNotFoundException e) {
        return ApiResponse.fail("F001", e.getMessage());
    }
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(FileNotFoundException.class)
    public ApiResponse<Object> handler(FileNotFoundException e) {
        return ApiResponse.fail("F002", e.getMessage());
    }
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(ServerFileNotFoundException.class)
    public ApiResponse<Object> handler(ServerFileNotFoundException e) {
        return ApiResponse.fail("S001", e.getMessage());
    }
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(PartReportNotFoundException.class)
    public ApiResponse<Object> handler(PartReportNotFoundException e) {
        return ApiResponse.fail("R001", e.getMessage());
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(ReportNotFoundException.class)
    public ApiResponse<Object> handler(ReportNotFoundException e) {
        return ApiResponse.fail("R002", e.getMessage());
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(HairBookNotFoundException.class)
    public ApiResponse<Object> handler(HairBookNotFoundException e) {
        return ApiResponse.fail("H001", e.getMessage());
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<Object> methodArgumentNotValidException(MethodArgumentNotValidException e) {
        BindingResult bindingResult = e.getBindingResult();
        FieldError fieldError = bindingResult.getFieldError();
        return ApiResponse.fail("B001", fieldError.getDefaultMessage());
    }
}
