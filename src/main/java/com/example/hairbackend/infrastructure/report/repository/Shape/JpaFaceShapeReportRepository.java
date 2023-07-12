package com.example.hairbackend.infrastructure.report.repository.Shape;

import com.example.hairbackend.domain.face.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.face.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaFaceShapeReportRepository extends JpaRepository<FaceShapeReport, Long> {
    FaceShapeReport findFaceShapeReportByFaceShapeTypeAndFaceLengthType(FaceShapeType faceShapeType, FaceLengthType faceLengthType);
}
