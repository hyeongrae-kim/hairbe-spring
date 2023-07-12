package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.DescriptionOfEffect;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import com.example.hairbackend.domain.report.repository.DescriptionOfEffectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
public class DescriptionOfEffectRepositoryAdapter implements DescriptionOfEffectRepository {

    private final JpaDescriptionOfEffectRepository jpaDescriptionOfEffectRepository;
    @Override
    public DescriptionOfEffect getDescriptionOfEffect(Long descriptionOfEffectId) {
        return jpaDescriptionOfEffectRepository.findById(descriptionOfEffectId).orElseThrow(NoSuchElementException::new);
    }
}
