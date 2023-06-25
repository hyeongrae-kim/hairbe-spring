package com.example.hairbackend.domain.user.repository;

import com.example.hairbackend.domain.user.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository{
    Optional<User> findByName(String name);
    boolean existsByName(String name);
    User save(User user);
    Optional<User> findById(Long id);
    void deleteAll();
    List<User> findAll();

}
