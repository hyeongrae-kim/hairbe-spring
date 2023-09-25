package com.example.hairbackend.presentation.user;

import com.example.hairbackend.domain.user.service.PrivacyPolicyService;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.user.request.PrivacyPolicyAgreementRequest;
import com.example.hairbackend.presentation.user.request.UpdatePrivacyPolicyRequest;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/privacyPolicy")
public class PrivacyPolicyController {
    private final PrivacyPolicyService privacyPolicyService;

    @Operation(summary = "정책 업데이트", description = "사용자 정책 업데이트")
    @PostMapping("")
    public ApiResponse existCheckName(@RequestBody UpdatePrivacyPolicyRequest request) {
        privacyPolicyService.update(request.getPrivacyPolicyAgreementRequest().toEntity(), request.getUsername());
        return ApiResponse.success("Ok");
    }
}
