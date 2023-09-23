package com.example.hairbackend.domain.analysisFace.repository;

import com.example.hairbackend.domain.analysisFace.entity.FaceImage;

public interface FaceImageRepository{
    FaceImage findById(Long id);
    boolean existsByServerFilename(String username);
    FaceImage save(FaceImage faceImage);
}
