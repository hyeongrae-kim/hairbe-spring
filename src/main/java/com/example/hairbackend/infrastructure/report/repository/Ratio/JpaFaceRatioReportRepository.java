package com.example.hairbackend.infrastructure.report.repository.Ratio;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceRatioType;
import com.example.hairbackend.domain.report.entity.FaceRatioReport;
import com.example.hairbackend.domain.user.entity.Language;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaFaceRatioReportRepository extends JpaRepository<FaceRatioReport, Long> {
    @Cacheable("faceRatioReport")
    Optional<FaceRatioReport> findByFaceRatioTypeAndLanguage(FaceRatioType faceRatioType, Language language);
}
