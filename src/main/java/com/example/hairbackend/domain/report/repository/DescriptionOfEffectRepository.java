package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.report.entity.DescriptionOfEffect;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;

public interface DescriptionOfEffectRepository {
    DescriptionOfEffect getDescriptionOfEffect(Long effectId);
//    DescriptionOfEffect getDescriptionOfEffectByEffectIdAndIsRecommended(EffectOfStyle effect, Boolean isRecommended);
}
