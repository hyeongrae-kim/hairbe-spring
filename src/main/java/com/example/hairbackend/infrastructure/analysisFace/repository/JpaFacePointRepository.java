package com.example.hairbackend.infrastructure.analysisFace.repository;

import com.example.hairbackend.domain.analysisFace.entity.FacePoint;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaFacePointRepository extends JpaRepository<FacePoint,Long> {

}
