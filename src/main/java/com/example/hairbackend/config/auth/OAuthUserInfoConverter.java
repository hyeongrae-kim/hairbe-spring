package com.example.hairbackend.config.auth;

import java.util.Map;

@FunctionalInterface
public interface OAuthUserInfoConverter {
    OAuthUserInfo convert(String providerId, Map<String,Object> attributes);
}