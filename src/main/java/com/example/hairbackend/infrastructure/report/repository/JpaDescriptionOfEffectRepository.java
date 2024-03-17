package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.DescriptionOfEffect;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaDescriptionOfEffectRepository extends JpaRepository<DescriptionOfEffect, Long> {
    @Override
    @Cacheable("descriptionsOfEffect")
    List<DescriptionOfEffect> findAll();
}
