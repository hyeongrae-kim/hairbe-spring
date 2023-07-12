package com.example.hairbackend.infrastructure.report.repository.Philtrum;

import com.example.hairbackend.domain.face.entity.Enum.FacePhiltrumType;
import com.example.hairbackend.domain.report.entity.FacePhiltrumReport;
import com.example.hairbackend.domain.report.repository.FacePhiltrumReportRepository;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaFacePhiltrumReportRepository extends JpaRepository<FacePhiltrumReport, Long> {
    FacePhiltrumReport findFacePhiltrumReportByFacePhiltrumType(FacePhiltrumType facePhiltrumType);
}
