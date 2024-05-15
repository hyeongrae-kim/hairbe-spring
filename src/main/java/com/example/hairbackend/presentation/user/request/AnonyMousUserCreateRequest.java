package com.example.hairbackend.presentation.user.request;

import com.example.hairbackend.domain.user.entity.Language;
import lombok.*;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AnonyMousUserCreateRequest {
    private DeviceInfoRequest deviceInfoRequest;
    private PrivacyPolicyAgreementRequest privacyPolicyAgreementRequest;
    private Language language = Language.KO;
    private String paymentId = "";
}
