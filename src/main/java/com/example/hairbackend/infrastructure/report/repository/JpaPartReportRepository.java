package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.face.entity.FaceLengthType;
import com.example.hairbackend.domain.face.entity.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface JpaPartReportRepository extends JpaRepository<FaceShapeReport, Long> {
    Optional<FaceShapeReport> findByFaceRatioTypeAndFaceShapeType(FaceLengthType faceLengthType, FaceShapeType faceShapeType);
}
