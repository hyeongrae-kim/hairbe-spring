package com.example.hairbackend.infrastructure.analysisFace.repository;

import com.example.hairbackend.domain.common.exception.FaceAnalysisNotFoundException;
import com.example.hairbackend.domain.analysisFace.entity.FaceAnalysis;
import com.example.hairbackend.domain.analysisFace.repository.FaceAnalysisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FaceAnalysisRepositoryAdapter implements FaceAnalysisRepository {
    private final JpaFaceAnalysisRepository jpaFaceAnalysisRepository;

    @Override
    public FaceAnalysis save(FaceAnalysis faceAnalysis) {
        return jpaFaceAnalysisRepository.save(faceAnalysis);
    }

    @Override
    public FaceAnalysis findById(Long id) {
        return jpaFaceAnalysisRepository.findById(id).orElseThrow(() -> new FaceAnalysisNotFoundException("얼굴분석결과를 찾을 수 없습니다."));
    }
}
