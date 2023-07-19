package com.example.hairbackend.domain.user.repository;

import com.example.hairbackend.domain.user.entity.User;

import java.util.List;

public interface UserRepository{
    User findByName(String name);
    boolean existsByName(String name);
    User save(User user);
    User findById(Long id);

    List<User> findByPrivacyPolicyAgreementAdvertisementConsent(Boolean state);

}
