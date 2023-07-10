package com.example.hairbackend.application.user;

import com.example.hairbackend.domain.common.exception.DuplicateUserNameException;
import com.example.hairbackend.domain.common.exception.UserNotFoundException;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import com.example.hairbackend.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Transactional
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public User findUserByName(String name) {
        return userRepository.findByName(name);
    }

    @Override
    public User create(User user) {
        duplicatedName(user.getName());
        return userRepository.save(user);
    }

    @Override
    public void duplicatedName(String name) {
        if(existsUserByName(name)) {
            throw new DuplicateUserNameException("이미 존재하는 아이디입니다.");
        }
    }

    @Override
    public User updatePhoneNumber(String phoneNumber,String username) {
        User user = userRepository.findByName(username);
        user.updatePhoneNumber(phoneNumber);
        return user;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsUserByName(String name) {
        return userRepository.existsByName(name);
    }
}
