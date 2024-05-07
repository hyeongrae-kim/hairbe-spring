package com.example.hairbackend.domain.user.service;

import com.example.hairbackend.domain.user.entity.PrivacyPolicyAgreement;
import com.example.hairbackend.domain.user.entity.User;

import java.util.List;

public interface UserService {
    User create(User user, PrivacyPolicyAgreement privacyPolicyAgreement);
    User getUserByName(String name);
    User getUserByToken(String token);
    boolean existsUserByName(String name);
    void duplicatedName(String name);
    List<String> getTokenListByAdvertisementConsent();
    List<String> getTokenList();
    User updatePhoneNumber(String phoneNumber,String username);
    User updateToken(String username, String newToken, String beforeToken);
    User updatePaymentId(String paymentId, String username);
}
