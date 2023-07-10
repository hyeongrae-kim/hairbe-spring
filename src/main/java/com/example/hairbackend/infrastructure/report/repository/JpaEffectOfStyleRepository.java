package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaEffectOfStyleRepository extends JpaRepository<EffectOfStyle, Long> {
    EffectOfStyle findEffectOfStyleById(Long effectOfStyleId);
    List<EffectOfStyle> findAll();
    List<EffectOfStyle> findEffectOfStyleByHairStyle(HairStyle hairStyle);

    List<EffectOfStyle> findEffectOfStyleByHairStyleCategory(Category category);
}
