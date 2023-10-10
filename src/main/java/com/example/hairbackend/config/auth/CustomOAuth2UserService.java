package com.example.hairbackend.config.auth;

import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;
import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final UserRepository userRepository;
    private final HttpSession httpSession;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2UserService<OAuth2UserRequest, OAuth2User> delegate = new DefaultOAuth2UserService();
        String oAuth2Provider = userRequest.getClientRegistration().getRegistrationId();

        OAuth2User oAuth2User = delegate.loadUser(userRequest);
        String providerAttributeName = userRequest.getClientRegistration().getProviderDetails()
                .getUserInfoEndpoint().getUserNameAttributeName();

        OAuthUserInfo oAuthUserInfo = OAuthUserInfo
                .create(oAuth2Provider, providerAttributeName, oAuth2User.getAttributes());

        User user = userRepository.findByEmail(oAuthUserInfo.getEmail())
                .orElseGet(() -> userRepository.save(oAuthUserInfo.toEntity()));

//        httpSession.setAttribute("user", SessionUser.fromEntity(user));

        return new DefaultOAuth2User(
                Collections.singleton(user.getAuthority()),
                oAuthUserInfo.getAttributes(),
                oAuthUserInfo.getProviderAttributeName());
    }

    private User saveUser(OAuthUserInfo oAuthUserInfo){
        return userRepository.findByEmail(oAuthUserInfo.getEmail())
                .map(user -> {
                    user.updateLastLoginDate();
                    return userRepository.save(user);
                })
                .orElseGet(() -> userRepository.save(oAuthUserInfo.toEntity()));
    }
}