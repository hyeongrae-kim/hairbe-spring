package com.example.hairbackend.infrastructure.face.repository;

import com.example.hairbackend.domain.face.entity.FacePoint;
import com.example.hairbackend.domain.face.entity.FaceRatio;
import com.example.hairbackend.domain.face.repository.FacePointRepository;
import com.example.hairbackend.domain.face.repository.FaceRatioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FacePointRepositoryAdapter implements FacePointRepository {
    private final JpaFacePointRepository jpaFacePointRepository;

    @Override
    public FacePoint save(FacePoint facePoint) {
        return jpaFacePointRepository.save(facePoint);
    }
}
