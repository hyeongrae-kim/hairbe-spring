package com.example.hairbackend.presentation.user.request;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Data
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserPhoneNumberRequest {
    @NotBlank(message = "휴대폰 번호를 입력해주세요")
    @Pattern(regexp = "(01[016789])(\\d{3,4})(\\d{4})", message = "잘못된 휴대폰 번호 입니다.")
    private String phoneNumber;

    @NotBlank
    private String username;
}
