package com.example.hairbackend.infrastructure.face.repository;

import com.example.hairbackend.domain.face.entity.FaceImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaFaceImageRepository extends JpaRepository<FaceImage,Long> {
    Optional<FaceImage> findByUserName(String username);
    boolean existsByUserName(String username);
    FaceImage save(FaceImage faceImage);
}
