package com.example.hairbackend.application.user;

import com.example.hairbackend.domain.common.exception.DuplicateUserNameException;
import com.example.hairbackend.domain.common.exception.IncorrectAccessException;
import com.example.hairbackend.domain.common.exception.PrivacyPolicyStateException;
import com.example.hairbackend.domain.common.exception.UserNotFoundException;
import com.example.hairbackend.domain.user.entity.PrivacyPolicyAgreement;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import com.example.hairbackend.domain.user.service.PrivacyPolicyService;
import com.example.hairbackend.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Transactional
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PrivacyPolicyService privacyPolicyService;

    @Override
    @Transactional(readOnly = true)
    public User getUserByName(String name) {
        return userRepository.findByName(name);
    }

    @Override
    public User getUserByToken(String token) {
        List<User> users = userRepository.findAllByToken(token);
        if(users.isEmpty()){
            throw new UserNotFoundException("해당 토큰의 유저는 존재하지 않습니다.");
        }
        return users.get(0); // 가장 최근의 User 반환
//        return userRepository.findByToken(token);
    }

    @Override
    public User create(User user, PrivacyPolicyAgreement privacyPolicyAgreement) {
        if (privacyPolicyAgreement.getPrivacyPolicyConsent().equals(false)) {
            throw new PrivacyPolicyStateException("개인정보동의가 승인되지 않았습니다.");
        }
        duplicatedName(user.getName());
        User save_user = userRepository.save(user);
        privacyPolicyAgreement.update(user);
        privacyPolicyService.save(privacyPolicyAgreement);
        return save_user;
    }

    @Override
    public void duplicatedName(String name) {
        if (existsUserByName(name)) {
            throw new DuplicateUserNameException("이미 존재하는 아이디입니다.");
        }
    }

    @Override
    public List<String> getTokenListByAdvertisementConsent() {
        List<User> users = userRepository.findByPrivacyPolicyAgreementAdvertisementConsent(true);
        return users.stream()
                .map(user -> user.getDeviceInfo().getToken())
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getTokenList() {
        return userRepository.findTokenAll();
    }

    @Override
    public User updatePhoneNumber(String phoneNumber, String username) {
        User user = userRepository.findByName(username);
        user.updatePhoneNumber(phoneNumber);
        return user;
    }

    @Override
    public User updateToken(String username, String newToken, String beforeToken) {
        User user = userRepository.findByName(username);
        if (!user.getDeviceInfo().getToken().equals(beforeToken) && !beforeToken.isEmpty()) {
            throw new IncorrectAccessException("잘못된 접근입니다. - 토큰정보가 일치하지 않습니다.");
        }
        user.updateToken(newToken);
        return user;
    }

    @Override
    public User updatePaymentId(String paymentId, String username) {
        User user = userRepository.findByName(username);
        user.updatePaymentId(paymentId);
        return user;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsUserByName(String name) {
        return userRepository.existsByName(name);
    }
}
