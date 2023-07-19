package com.example.hairbackend.infrastructure.face.repository;

import com.example.hairbackend.domain.face.entity.FaceAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaFaceAnalysisRepository extends JpaRepository<FaceAnalysis,Long> {
}
