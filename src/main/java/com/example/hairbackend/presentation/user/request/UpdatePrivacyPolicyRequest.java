package com.example.hairbackend.presentation.user.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class UpdatePrivacyPolicyRequest {
    private PrivacyPolicyAgreementRequest privacyPolicyAgreementRequest;
    private String username;
}
