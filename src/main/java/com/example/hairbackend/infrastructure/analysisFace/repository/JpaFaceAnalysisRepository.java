package com.example.hairbackend.infrastructure.analysisFace.repository;

import com.example.hairbackend.domain.analysisFace.entity.FaceAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaFaceAnalysisRepository extends JpaRepository<FaceAnalysis,Long> {
}
