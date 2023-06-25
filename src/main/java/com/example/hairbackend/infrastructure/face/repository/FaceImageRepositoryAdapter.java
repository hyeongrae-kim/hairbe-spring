package com.example.hairbackend.infrastructure.face.repository;

import com.example.hairbackend.domain.face.entity.FaceImage;
import com.example.hairbackend.domain.face.repository.FaceImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class FaceImageRepositoryAdapter implements FaceImageRepository {
    private final JpaFaceImageRepository jpaFaceImageRepository;
    @Override
    public Optional<FaceImage> findByUserName(String username) {
        return jpaFaceImageRepository.findByUserName(username);
    }

    @Override
    public boolean existsByUserName(String username) {
        return jpaFaceImageRepository.existsByUserName(username);
    }

    @Override
    public FaceImage save(FaceImage faceImage) {
        return jpaFaceImageRepository.save(faceImage);
    }
}
