package com.example.hairbackend.infrastructure.face.repository;

import com.example.hairbackend.domain.face.entity.FaceAnalysis;
import com.example.hairbackend.domain.face.entity.FaceFeature;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaFaceFeatureRepository extends JpaRepository<FaceFeature,Long> {
}
