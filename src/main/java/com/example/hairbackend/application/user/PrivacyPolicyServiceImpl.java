package com.example.hairbackend.application.user;

import com.example.hairbackend.domain.user.entity.PrivacyPolicyAgreement;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.PrivacyPolicyRepository;
import com.example.hairbackend.domain.user.repository.UserRepository;
import com.example.hairbackend.domain.user.service.PrivacyPolicyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PrivacyPolicyServiceImpl implements PrivacyPolicyService {
    private final PrivacyPolicyRepository privacyPolicyRepository;
    private final UserRepository userRepository;
    @Override
    public PrivacyPolicyAgreement getPrivacyPolicy(User user) {
        return privacyPolicyRepository.findByUser(user);
    }

    @Override
    public PrivacyPolicyAgreement save(User user) {
        PrivacyPolicyAgreement privacyPolicyAgreement = PrivacyPolicyAgreement.builder().user(user).build();
        return privacyPolicyRepository.save(privacyPolicyAgreement);
    }

    @Override
    public void update(PrivacyPolicyAgreement privacyPolicyAgreement, String username) {
        User user = userRepository.findByName(username);
        PrivacyPolicyAgreement find_privacyPolicyAgreement = privacyPolicyRepository.findByUser(user);
        find_privacyPolicyAgreement.updateConsent(privacyPolicyAgreement);
    }
}
