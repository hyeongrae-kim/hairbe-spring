package com.example.hairbackend.presentation.user.request;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserPaymentIdRequest {
    @NotBlank(message = "결제 ID를 입력해주세요")
    private String paymentId;

    @NotBlank
    private String username;
}
