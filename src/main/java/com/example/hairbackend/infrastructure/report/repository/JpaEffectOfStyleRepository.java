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
//      hairStyle은 객체가 아니라 enum 열거형 변수라 그 안에 있는 category는 가져오지 못해여
//    List<EffectOfStyle> findEffectOfStyleByHairStyleCategory(Category category);
}
