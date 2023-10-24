package com.example.hairbackend.infrastructure.report.repository.Feature;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceEyesSizeType;
import com.example.hairbackend.domain.report.entity.FaceEyesReport;
import com.example.hairbackend.domain.user.entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaFaceEyesReportRepository extends JpaRepository<FaceEyesReport, Long> {

    Optional<FaceEyesReport> findByFaceEyesSizeTypeAndLanguage(FaceEyesSizeType faceEyesSizeType, Language language);
}
