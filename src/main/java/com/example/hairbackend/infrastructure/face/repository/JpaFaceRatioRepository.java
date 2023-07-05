package com.example.hairbackend.infrastructure.face.repository;

import com.example.hairbackend.domain.face.entity.FaceImage;
import com.example.hairbackend.domain.face.entity.FaceRatio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaFaceRatioRepository extends JpaRepository<FaceRatio,Long> {
}
