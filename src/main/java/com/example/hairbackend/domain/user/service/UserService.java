package com.example.hairbackend.domain.user.service;

import com.example.hairbackend.domain.user.entity.User;

public interface UserService {
    User create(User user);
    User findUserByName(String name);
    boolean existsUserByName(String name);
    void duplicatedName(String name);

    User updatePhoneNumber(String phoneNumber,String username);
}
