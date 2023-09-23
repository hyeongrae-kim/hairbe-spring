package com.example.hairbackend.infrastructure.analysisFace.repository;

import com.example.hairbackend.domain.analysisFace.entity.FacePoint;
import com.example.hairbackend.domain.analysisFace.repository.FacePointRepository;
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
