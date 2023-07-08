package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.DescriptionOfEachEffect;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaDescriptionOfEachEffectRepository extends JpaRepository<DescriptionOfEachEffect, Long> {

}
