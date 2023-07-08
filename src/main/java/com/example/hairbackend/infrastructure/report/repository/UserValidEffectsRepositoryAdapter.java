package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.UserValidEffects;
import com.example.hairbackend.domain.report.repository.UserValidEffectsRepository;
import com.example.hairbackend.infrastructure.report.repository.JpaUserValidEffectsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
@RequiredArgsConstructor
public class UserValidEffectsRepositoryAdapter implements UserValidEffectsRepository {

    private final JpaUserValidEffectsRepository jpaUserValidEffectsRepository;

    @Override
    public UserValidEffects save(UserValidEffects userValidEffects) {
        return jpaUserValidEffectsRepository.save(userValidEffects);
    }

    @Override
    public List<UserValidEffects> findByResultsId(Long userFaceAnalysisResultsId) {
        return jpaUserValidEffectsRepository.findByUserFaceAnalysisResultsId(userFaceAnalysisResultsId);
    }
}
