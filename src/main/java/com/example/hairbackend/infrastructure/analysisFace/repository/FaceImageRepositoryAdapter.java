package com.example.hairbackend.infrastructure.analysisFace.repository;

import com.example.hairbackend.domain.common.exception.FileNotFoundException;
import com.example.hairbackend.domain.analysisFace.entity.FaceImage;
import com.example.hairbackend.domain.analysisFace.repository.FaceImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FaceImageRepositoryAdapter implements FaceImageRepository {
    private final JpaFaceImageRepository jpaFaceImageRepository;

    @Override
    public FaceImage findById(Long id) {
        return jpaFaceImageRepository.findById(id).orElseThrow(() -> new FileNotFoundException("파일을 찾지 못했습니다."));
    }

    @Override
    public boolean existsByServerFilename(String username) {
        return jpaFaceImageRepository.existsByServerFilename(username);
    }

    @Override
    public FaceImage save(FaceImage faceImage) {
        return jpaFaceImageRepository.save(faceImage);
    }
}
