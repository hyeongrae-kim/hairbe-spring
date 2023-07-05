package com.example.hairbackend.infrastructure.face.repository;

import com.example.hairbackend.domain.face.entity.FaceImage;
import com.example.hairbackend.domain.face.entity.FaceRatio;
import com.example.hairbackend.domain.face.repository.FaceImageRepository;
import com.example.hairbackend.domain.face.repository.FaceRatioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class FaceRatioRepositoryAdapter implements FaceRatioRepository {
    private final JpaFaceRatioRepository jpaFaceRatioRepository;

    @Override
    public FaceRatio save(FaceRatio faceRatio) {
        return jpaFaceRatioRepository.save(faceRatio);
    }
}
