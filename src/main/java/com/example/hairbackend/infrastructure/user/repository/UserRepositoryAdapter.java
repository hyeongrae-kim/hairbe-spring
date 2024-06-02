package com.example.hairbackend.infrastructure.user.repository;

import com.example.hairbackend.domain.common.exception.IncorrectAccessException;
import com.example.hairbackend.domain.common.exception.UserNotFoundException;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepository {
    private final JpaUserRepository jpaUserRepository;
    @Override
    public User findByName(String name) {
        return jpaUserRepository.findByName(name).orElseThrow(() -> new UserNotFoundException("사용자를 찾을 수 없습니다."));
    }

    @Override
    public User findByToken(String token) {
        return jpaUserRepository.findByDeviceInfoToken(token);
    }

    @Override
    public boolean existsByName(String name) {
        return jpaUserRepository.existsByName(name);
    }

    @Override
    public boolean existsByUserNameAndToken(String name, String token){
        if (!jpaUserRepository.existsByNameAndDeviceInfoToken(name, token)) {
            throw new IncorrectAccessException("잘못된 접근입니다. - 사용자를 찾을 수 없습니다.");
        }
        return true;
    }

    @Override
    public User save(User user) {
        return jpaUserRepository.save(user);
    }

    @Override
    public User findById(Long id) {
        return jpaUserRepository.findById(id).orElseThrow(() -> new UserNotFoundException("사용자를 찾을 수 없습니다."));
    }

    @Override
    public List<User> findByPrivacyPolicyAgreementAdvertisementConsent(Boolean state) {
        return jpaUserRepository.findByPrivacyPolicyAgreementAdvertisementConsent(state);
    }

    @Override
    public List<String> findTokenAll() {
        return jpaUserRepository.findTokenAll();
    }

    @Override
    public List<User> findAllByToken(String token) {
        return jpaUserRepository.findAllByDeviceInfoTokenOrderByCreatedDateDesc(token);
    }
}
