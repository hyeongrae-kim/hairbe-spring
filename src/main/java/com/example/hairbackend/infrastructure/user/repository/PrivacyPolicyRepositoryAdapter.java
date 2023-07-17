package com.example.hairbackend.infrastructure.user.repository;

import com.example.hairbackend.domain.common.exception.PrivacyPolicyNotFoundException;
import com.example.hairbackend.domain.user.entity.PrivacyPolicyAgreement;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.PrivacyPolicyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PrivacyPolicyRepositoryAdapter implements PrivacyPolicyRepository {
    private final JpaPrivacyPolicyRepository jpaPrivacyPolicyRepository;

    @Override
    public PrivacyPolicyAgreement save(PrivacyPolicyAgreement privacyPolicyAgreement) {
        return jpaPrivacyPolicyRepository.save(privacyPolicyAgreement);
    }

    @Override
    public PrivacyPolicyAgreement findByUser(User user) {
        return jpaPrivacyPolicyRepository.findByUser(user).orElseThrow(() -> new PrivacyPolicyNotFoundException("사용자의 정책이 존재하지 않습니다. 관리자에게 문의하세요"));
    }
}
