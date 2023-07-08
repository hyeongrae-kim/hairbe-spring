package com.example.hairbackend.infrastructure.report.repository.Ratio;

import com.example.hairbackend.domain.face.entity.Enum.FaceRatioType;
import com.example.hairbackend.domain.report.entity.FaceRatioReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaFaceRatioReportRepository extends JpaRepository<FaceRatioReport, Long> {
    FaceRatioReport findFaceRatioReportByFaceRatioType(FaceRatioType faceRatioType);
}
