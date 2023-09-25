package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.report.entity.DescriptionOfEffect;

public interface DescriptionOfEffectRepository {
    DescriptionOfEffect findById(Long effectId);
//    DescriptionOfEffect getDescriptionOfEffectByEffectIdAndIsRecommended(EffectOfStyle effect, Boolean isRecommended);
}
