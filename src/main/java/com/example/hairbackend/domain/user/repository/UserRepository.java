package com.example.hairbackend.domain.user.repository;

import com.example.hairbackend.domain.user.entity.User;

import java.util.List;

public interface UserRepository{
    User findByName(String name);
    User findByToken(String token);
    boolean existsByName(String name);
    User save(User user);
    User findById(Long id);
    boolean existsByUserNameAndToken(String name, String token);
    List<User> findByPrivacyPolicyAgreementAdvertisementConsent(Boolean state);

    List<String> findTokenAll();

    List<User> findAllByToken(String token);
}
