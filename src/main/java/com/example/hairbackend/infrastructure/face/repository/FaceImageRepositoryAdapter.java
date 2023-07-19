package com.example.hairbackend.infrastructure.face.repository;

import com.example.hairbackend.domain.common.exception.FileNotFoundException;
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
    public FaceImage findByUserName(String username) {
        return jpaFaceImageRepository.findByUserName(username).orElseThrow(() -> new FileNotFoundException("파일을 찾지 못했습니다."));
    }

    @Override
    public FaceImage findById(Long id) {
        return jpaFaceImageRepository.findById(id).orElseThrow(() -> new FileNotFoundException("파일을 찾지 못했습니다."));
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
