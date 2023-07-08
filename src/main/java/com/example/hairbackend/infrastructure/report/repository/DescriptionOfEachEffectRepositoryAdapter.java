package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.DescriptionOfEachEffect;
import com.example.hairbackend.domain.report.repository.DescriptionOfEachEffectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DescriptionOfEachEffectRepositoryAdapter implements DescriptionOfEachEffectRepository {

    private final JpaDescriptionOfEachEffectRepository jpaDescriptionOfEachEffectRepository;
    @Override
    public DescriptionOfEachEffect getDescriptionOfEachEffect(Long effectId) {
        return jpaDescriptionOfEachEffectRepository.findById(effectId).get();
    }
}
