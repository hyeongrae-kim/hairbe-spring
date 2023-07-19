package com.example.hairbackend.infrastructure.user.repository;

import com.example.hairbackend.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JpaUserRepository extends JpaRepository<User, Long> {
    Optional<User> findByName(String name);
    boolean existsByName(String name);
    List<User> findByPrivacyPolicyAgreementAdvertisementConsent(Boolean state);
}
