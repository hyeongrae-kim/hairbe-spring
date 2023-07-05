package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.face.entity.FaceRatioType;
import com.example.hairbackend.domain.face.entity.FaceShapeType;
import com.example.hairbackend.domain.report.entity.PartReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface JpaPartReportRepository extends JpaRepository<PartReport, Long> {
    Optional<PartReport> findByFaceRatioTypeAndFaceShapeType(FaceRatioType faceRatioType, FaceShapeType faceShapeType);
}
