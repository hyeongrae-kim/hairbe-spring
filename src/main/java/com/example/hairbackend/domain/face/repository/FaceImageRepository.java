package com.example.hairbackend.domain.face.repository;

import com.example.hairbackend.domain.face.entity.FaceImage;

import java.util.Optional;

public interface FaceImageRepository{
    FaceImage findByUserName(String username);
    FaceImage findById(Long id);
    boolean existsByUserName(String username);
    FaceImage save(FaceImage faceImage);
}
