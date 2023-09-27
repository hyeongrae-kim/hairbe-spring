package com.example.hairbackend.infrastructure.report.repository.Philtrum;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FacePhiltrumType;
import com.example.hairbackend.domain.report.entity.FacePhiltrumReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaFacePhiltrumReportRepository extends JpaRepository<FacePhiltrumReport, Long> {
    Optional<FacePhiltrumReport> findByFacePhiltrumType(FacePhiltrumType facePhiltrumType);
}
