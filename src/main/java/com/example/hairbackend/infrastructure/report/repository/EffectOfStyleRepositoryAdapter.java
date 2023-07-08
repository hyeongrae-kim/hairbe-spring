package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import com.example.hairbackend.domain.report.repository.EffectOfStyleRepository;
import com.example.hairbackend.infrastructure.report.repository.JpaEffectOfStyleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EffectOfStyleRepositoryAdapter implements EffectOfStyleRepository {

    private final JpaEffectOfStyleRepository jpaEffectOfStyleRepository;

    @Override
    public EffectOfStyle getEffectOfStyleById(Long effectOfStyleId) {
        return jpaEffectOfStyleRepository.findEffectOfStyleById(effectOfStyleId);
    }

    @Override
    public List<EffectOfStyle> getAllEffectOfStyle() {
        return jpaEffectOfStyleRepository.findAll();
    }
}
