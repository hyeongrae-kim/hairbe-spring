package com.example.hairbackend.infrastructure.report.repository.Shape;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.user.entity.Language;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaFaceShapeReportRepository extends JpaRepository<FaceShapeReport, Long> {
    @Cacheable("faceShapeReport")
    Optional<FaceShapeReport> findByFaceShapeTypeAndFaceLengthTypeAndLanguage(FaceShapeType faceShapeType, FaceLengthType faceLengthType, Language language);
}
