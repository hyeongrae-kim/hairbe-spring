package com.example.hairbackend.presentation.user.request;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserTokenRequest {
    @NotBlank
    private String username;
    @NotBlank
    private String newToken;
    @NotBlank
    private String beforeToken;
}
