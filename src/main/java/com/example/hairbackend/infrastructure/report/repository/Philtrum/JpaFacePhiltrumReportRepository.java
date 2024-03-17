package com.example.hairbackend.infrastructure.report.repository.Philtrum;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FacePhiltrumType;
import com.example.hairbackend.domain.report.entity.FacePhiltrumReport;
import com.example.hairbackend.domain.user.entity.Language;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaFacePhiltrumReportRepository extends JpaRepository<FacePhiltrumReport, Long> {
    @Cacheable("facePhiltrumReport")
    Optional<FacePhiltrumReport> findByFacePhiltrumTypeAndLanguage(FacePhiltrumType facePhiltrumType, Language language);
}
