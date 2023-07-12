package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;

import java.util.List;

public interface EffectOfStyleRepository {

    EffectOfStyle getEffectOfStyleById(Long effectOfStyleId);
    List<EffectOfStyle> getAllEffectOfStyle();
//    List<EffectOfStyle> getEffectsByCategory(Category category);
    List<EffectOfStyle> getEffectsByHairStyle(HairStyle hairStyle);
}
