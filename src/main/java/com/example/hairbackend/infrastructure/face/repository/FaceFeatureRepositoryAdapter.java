package com.example.hairbackend.infrastructure.face.repository;

import com.example.hairbackend.domain.face.entity.FaceFeature;
import com.example.hairbackend.domain.face.entity.FaceRatio;
import com.example.hairbackend.domain.face.repository.FaceFeatureRepository;
import com.example.hairbackend.domain.face.repository.FaceRatioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FaceFeatureRepositoryAdapter implements FaceFeatureRepository {
    private final JpaFaceFeatureRepository jpaFaceFeatureRepository;

    @Override
    public FaceFeature save(FaceFeature faceFeature) {
        return jpaFaceFeatureRepository.save(faceFeature);
    }
}
