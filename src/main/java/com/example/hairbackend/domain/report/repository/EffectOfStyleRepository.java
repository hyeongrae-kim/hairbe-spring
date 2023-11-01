package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import com.example.hairbackend.domain.user.entity.Language;

import java.util.List;

public interface EffectOfStyleRepository {

    EffectOfStyle findById(Long effectOfStyleId);
    List<EffectOfStyle> findAll();
    List<EffectOfStyle> findByLanguage(Language language);

    List<EffectOfStyle> findAllByHairStyle(HairStyle hairStyle);

    List<EffectOfStyle> findAllAndDescriptionByHairStyle(HairStyle hairStyle, Language language);
}
