package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.DescriptionOfEffect;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaDescriptionOfEffectRepository extends JpaRepository<DescriptionOfEffect, Long> {
    DescriptionOfEffect findDescriptionOfEffectByEffectOfStyleAndIsRecommended(EffectOfStyle effectOfStyle, Boolean isRecommended);
}
