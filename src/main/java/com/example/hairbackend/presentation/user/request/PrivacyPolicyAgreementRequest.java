package com.example.hairbackend.presentation.user.request;

import com.example.hairbackend.domain.user.entity.PrivacyPolicyAgreement;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Data
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PrivacyPolicyAgreementRequest {
    @NotNull(message = "광고성 수신동의 여부를 확인해주세요.")
    private Boolean advertisementConsent;
    @NotNull(message = "정책동의 여부를 확인해주세요.")
    @AssertTrue(message = "정책동의를 승인하지 않았습니다.")
    private Boolean privacyPolicyConsent;

    public PrivacyPolicyAgreement toEntity(){
        return PrivacyPolicyAgreement.builder()
                .advertisementConsent(advertisementConsent)
                .privacyPolicyConsent(privacyPolicyConsent)
                .build();
    }
}
