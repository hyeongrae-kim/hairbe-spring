package com.example.hairbackend.infrastructure.user.repository;

import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepository {
    private final JpaUserRepository jpaUserRepository;
    @Override
    public Optional<User> findByName(String name) {
        return jpaUserRepository.findByName(name);
    }

    @Override
    public boolean existsByName(String name) {
        return jpaUserRepository.existsByName(name);
    }

    @Override
    public User save(User user) {
        return jpaUserRepository.save(user);
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpaUserRepository.findById(id);
    }

    @Override
    public void deleteAll() {
        jpaUserRepository.deleteAll();
    }

    @Override
    public List<User> findAll() {
        return jpaUserRepository.findAll();
    }
}
