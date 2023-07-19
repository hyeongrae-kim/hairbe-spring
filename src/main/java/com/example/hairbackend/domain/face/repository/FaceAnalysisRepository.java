package com.example.hairbackend.domain.face.repository;

import com.example.hairbackend.domain.face.entity.FaceAnalysis;

public interface FaceAnalysisRepository {
    FaceAnalysis save(FaceAnalysis faceAnalysis);
    FaceAnalysis findById(Long id);
}
