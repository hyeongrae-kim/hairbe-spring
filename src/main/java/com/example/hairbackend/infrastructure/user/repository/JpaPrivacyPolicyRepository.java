package com.example.hairbackend.infrastructure.user.repository;

import com.example.hairbackend.domain.user.entity.PrivacyPolicyAgreement;
import com.example.hairbackend.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaPrivacyPolicyRepository extends JpaRepository<PrivacyPolicyAgreement, Long> {
    Optional<PrivacyPolicyAgreement> findByUser(User user);
}
