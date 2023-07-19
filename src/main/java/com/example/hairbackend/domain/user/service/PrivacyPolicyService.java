package com.example.hairbackend.domain.user.service;

import com.example.hairbackend.domain.user.entity.PrivacyPolicyAgreement;
import com.example.hairbackend.domain.user.entity.User;

public interface PrivacyPolicyService {
    PrivacyPolicyAgreement getPrivacyPolicy(User user);
    PrivacyPolicyAgreement save(User user);
    void update(PrivacyPolicyAgreement privacyPolicyAgreement, String username);
}
