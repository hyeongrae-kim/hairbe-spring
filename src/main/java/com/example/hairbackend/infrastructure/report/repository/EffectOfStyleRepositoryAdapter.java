package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import com.example.hairbackend.domain.report.repository.EffectOfStyleRepository;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EffectOfStyleRepositoryAdapter implements EffectOfStyleRepository {
    private final JpaEffectOfStyleRepository jpaEffectOfStyleRepository;
    private final QueryDslEffectOfStyleRepository queryDslEffectOfStyleRepository;

    @Override
    public EffectOfStyle findById(Long effectOfStyleId) {
        return jpaEffectOfStyleRepository.findEffectOfStyleById(effectOfStyleId);
    }

    @Override
    public List<EffectOfStyle> findAll() {
        return jpaEffectOfStyleRepository.findAll();
    }

    @Override
    public List<EffectOfStyle> findByLanguage(Language language) {
        return jpaEffectOfStyleRepository.findByLanguage(language);
    }

    @Override
    public List<EffectOfStyle> findAllByHairStyle(HairStyle hairStyle) {
        return jpaEffectOfStyleRepository.findEffectOfStyleByHairStyle(hairStyle);
    }

    @Override
    public List<EffectOfStyle> findAllAndDescriptionByHairStyle(HairStyle hairStyle, Language language) {
        return queryDslEffectOfStyleRepository.findEffectOfStyleAndDescriptionByHairStyle(hairStyle, language);
    }
}
