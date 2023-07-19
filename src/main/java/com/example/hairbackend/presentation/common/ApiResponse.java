package com.example.hairbackend.presentation.common;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public final class ApiResponse<T> {

    private final boolean success;
    private final T data;
    private final Error error;

    public ApiResponse(boolean success, T data, Error error) {
        this.success = success;
        this.data = data;
        this.error = error;
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, data, null);
    }

    public static <T> ApiResponse<T> fail(Error error) {
        return new ApiResponse<>(false, null, error);
    }

    public static <T> ApiResponse<T> fail(String code, String message) {
        return new ApiResponse<>(false, null, new Error(code, message));
    }

    @Getter
    public static class Error {

        private final String code;
        private final String message;

        public Error(String code, String message) {
            this.code = code;
            this.message = message;
        }
    }
}