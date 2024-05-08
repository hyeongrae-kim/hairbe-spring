package com.example.hairbackend.presentation.user;

import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.service.UserService;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.user.request.*;
import com.example.hairbackend.presentation.user.response.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RequiredArgsConstructor
@RequestMapping("/user")
@RestController
public class UserController {
    private final UserService userService;

    @Operation(summary = "익명 유저 생성", description = "임시 익명유저 생성")
    @PostMapping("/create/anonymous")
    public ApiResponse<String> createAnonymous(@Valid @RequestBody AnonyMousUserCreateRequest request) {
        User user = userService.create(User.anonymousUser(request.getDeviceInfoRequest().toEntity(),request.getLanguage(), request.getPaymentId()), request.getPrivacyPolicyAgreementRequest().toEntity());
        return ApiResponse.success(user.getName());
    }

    @Operation(summary = "유저 존재여부 확인", description = "유저 존재여부 확인")
    @GetMapping("/{name}/exists")
    public ApiResponse<Boolean> existCheckName(@PathVariable String name) {
        return ApiResponse.success(userService.existsUserByName(name));
    }

    @Operation(summary = "핸드폰 번호 수집", description = "")
    @PostMapping("/phoneNumber")
    public ApiResponse<UserResponse> updatePhoneNumber(@Valid @RequestBody UserPhoneNumberRequest request) {
        return ApiResponse.success(UserResponse.fromEntity(userService.updatePhoneNumber(request.getPhoneNumber(), request.getUsername())));
    }

    @Operation(summary = "재발급 FCM토큰 수정", description = "기존 토큰값과 다를 시 update하는 API  요청성공 - true, 실패 - exception")
    @PostMapping("/token")
    public ApiResponse<Boolean> updateToken(@Valid @RequestBody UserTokenRequest request) {
        userService.updateToken(request.getUsername(), request.getNewToken(), request.getBeforeToken());
        return ApiResponse.success(true);
    }

    @Operation(summary = "결제 ID 업데이트", description = "결제 ID 업데이트")
    @PostMapping("/paymentId")
    public ApiResponse<Boolean> updatePaymentId(@Valid @RequestBody UserPaymentIdRequest request) {
        userService.updatePaymentId(request.getPaymentId(), request.getUsername());
        return ApiResponse.success(true);
    }
}
