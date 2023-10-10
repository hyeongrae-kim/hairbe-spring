package com.example.hairbackend.config.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;

import java.util.Arrays;
import java.util.Map;

@RequiredArgsConstructor
public enum OAuthProvider {
    GOOGLE("google", (providerAttributeName, attributes) ->
            OAuthUserInfo.builder()
                .email((String) attributes.get("email"))
                .name((String) attributes.get("name"))
                .providerAttributeName(providerAttributeName)
                .provider("google")
                .attributes(attributes)
                .build()
    ),
    KAKAO("kakao", (providerId, attributes) -> {
        Map<String, Object> account = (Map<String, Object>) attributes.get("kakao_account");

        return OAuthUserInfo.builder()
                .email((String) account.get("email"))
                .name((String) ((Map<String, Object>) account.get("profile")).get("nickname"))
                .providerAttributeName("id")
                .attributes(attributes)
                .provider("kakao")
                .build();
    })
    ;

    private final String name;
    private final OAuthUserInfoConverter converter;

    public static OAuthProvider getProvider(String name) {
        return Arrays.stream(OAuthProvider.values())
                .filter(provider -> provider.name.equals(name)).findAny()
                .orElseThrow(() -> new OAuth2AuthenticationException("존재하지않는 provider입니다."));
    }

    public OAuthUserInfo convert(String providerAttributeName, Map<String, Object> attributes) {
        return converter.convert(providerAttributeName, attributes);
    }
}