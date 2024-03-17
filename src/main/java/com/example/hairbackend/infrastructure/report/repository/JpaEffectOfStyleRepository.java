package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import com.example.hairbackend.domain.user.entity.Language;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaEffectOfStyleRepository extends JpaRepository<EffectOfStyle, Long> {
    EffectOfStyle findEffectOfStyleById(Long effectOfStyleId);
    @Cacheable("effectOfStyle")
    List<EffectOfStyle> findAll();
    List<EffectOfStyle> findByLanguage(Language language);
    List<EffectOfStyle> findEffectOfStyleByHairStyle(HairStyle hairStyle);
}
