package com.example.hairbackend.domain.user.repository;

import com.example.hairbackend.domain.user.entity.PrivacyPolicyAgreement;
import com.example.hairbackend.domain.user.entity.User;

public interface PrivacyPolicyRepository {
    PrivacyPolicyAgreement save(PrivacyPolicyAgreement privacyPolicyAgreement);
    PrivacyPolicyAgreement findByUser(User user);
}
