package com.example.hairbackend.domain.analysisFace.repository;

import com.example.hairbackend.domain.analysisFace.entity.FaceAnalysis;

public interface FaceAnalysisRepository {
    FaceAnalysis save(FaceAnalysis faceAnalysis);
    FaceAnalysis findById(Long id);
}
