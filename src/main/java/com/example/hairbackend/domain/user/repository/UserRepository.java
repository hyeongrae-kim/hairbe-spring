package com.example.hairbackend.domain.user.repository;

import com.example.hairbackend.domain.user.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository{
    User findByName(String name);
    boolean existsByName(String name);
    User save(User user);
    User findById(Long id);


}
