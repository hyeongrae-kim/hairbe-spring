package com.example.hairbackend.presentation.user.request;

import lombok.*;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AnonyMousUserCreateRequest {
    private DeviceInfoRequest deviceInfoRequest;
    private PrivacyPolicyAgreementRequest privacyPolicyAgreementRequest;
}
