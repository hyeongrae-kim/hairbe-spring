package com.example.hairbackend.domain.face.repository;

import com.example.hairbackend.domain.face.entity.FaceRatio;

import java.util.Optional;

public interface FaceRatioRepository {
    FaceRatio save(FaceRatio faceRatio);
}
