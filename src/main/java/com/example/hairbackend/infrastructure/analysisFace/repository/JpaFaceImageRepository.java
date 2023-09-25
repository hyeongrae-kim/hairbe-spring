package com.example.hairbackend.infrastructure.analysisFace.repository;

import com.example.hairbackend.domain.analysisFace.entity.FaceImage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaFaceImageRepository extends JpaRepository<FaceImage,Long> {
    boolean existsByServerFilename(String username);
}
