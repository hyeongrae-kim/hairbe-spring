package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.DescriptionOfEffect;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import com.example.hairbackend.domain.report.repository.DescriptionOfEffectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DescriptionOfEffectRepositoryAdapter implements DescriptionOfEffectRepository {

    private final JpaDescriptionOfEffectRepository jpaDescriptionOfEffectRepository;
    @Override
    public DescriptionOfEffect getDescriptionOfEffect(Long effectId) {
        return jpaDescriptionOfEffectRepository.findById(effectId).get();
    }

    @Override
    public DescriptionOfEffect getDescriptionOfEffectByEffectIdAndIsRecommended(EffectOfStyle effect, Boolean isRecommended) {
        return jpaDescriptionOfEffectRepository.findDescriptionOfEffectByEffectOfStyleAndIsRecommended(effect, isRecommended);
    }
}
