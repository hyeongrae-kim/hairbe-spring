package com.example.hairbackend.domain.face.repository;

import com.example.hairbackend.domain.face.entity.FaceImage;

import java.util.Optional;

public interface FaceImageRepository{
    Optional<FaceImage> findByUserName(String username);
    boolean existsByUserName(String username);
    FaceImage save(FaceImage faceImage);
}
