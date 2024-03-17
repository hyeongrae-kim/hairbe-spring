package com.example.hairbackend.infrastructure.report.repository.Temple;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceTempleType;
import com.example.hairbackend.domain.report.entity.FaceTempleReport;
import com.example.hairbackend.domain.user.entity.Language;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaFaceTempleReportRepository extends JpaRepository<FaceTempleReport, Long> {
    @Cacheable("faceTempleReport")
    Optional<FaceTempleReport> findByFaceTempleTypeAndLanguage(FaceTempleType faceTempleType, Language language);
}
