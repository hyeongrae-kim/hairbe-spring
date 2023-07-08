package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.face.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.face.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface JpaPartReportRepository extends JpaRepository<FaceShapeReport, Long> {
    Optional<FaceShapeReport> findByFaceRatioTypeAndFaceShapeType(FaceLengthType faceLengthType, FaceShapeType faceShapeType);
}
