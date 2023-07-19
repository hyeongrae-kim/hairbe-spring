package com.example.hairbackend.infrastructure.face.repository;

import com.example.hairbackend.domain.face.entity.FaceImage;
import com.example.hairbackend.domain.face.entity.FacePoint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaFacePointRepository extends JpaRepository<FacePoint,Long> {

}
