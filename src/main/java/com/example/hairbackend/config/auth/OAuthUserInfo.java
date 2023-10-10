package com.example.hairbackend.config.auth;

import com.example.hairbackend.domain.user.entity.Role;
import com.example.hairbackend.domain.user.entity.User;
import lombok.Builder;
import lombok.Getter;

import java.util.Map;

@Builder
@Getter
public class OAuthUserInfo {
    private String email;
    private String name;
    private String provider;
    private String providerAttributeName;
    private Map<String,Object> attributes;

    public static OAuthUserInfo create(String provider,
                                       String providerAttributeName,
                                       Map<String,Object> attributes) {
        OAuthProvider providerInfo = OAuthProvider.getProvider(provider);
        return providerInfo.convert(providerAttributeName, attributes);
    }

    public User toEntity() {
        return User.builder()
                .email(this.email)
                .name(this.name)
                .provider(this.provider)
                .authorities(Role.ANONYMOUS)
                .build();
    }
}