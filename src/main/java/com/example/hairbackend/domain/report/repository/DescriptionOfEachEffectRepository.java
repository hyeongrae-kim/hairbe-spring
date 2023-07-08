package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.report.entity.DescriptionOfEachEffect;

public interface DescriptionOfEachEffectRepository {
    DescriptionOfEachEffect getDescriptionOfEachEffect(Long effectId);
}
