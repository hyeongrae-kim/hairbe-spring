package com.example.hairbackend.infrastructure.report.repository.Feature;

import com.example.hairbackend.domain.face.entity.Enum.FaceFeatureType;
import com.example.hairbackend.domain.report.entity.FaceFeatureReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaFaceFeatureReportRepository extends JpaRepository<FaceFeatureReport, Long> {

    FaceFeatureReport findFaceFeatureReportByFaceFeatureType(FaceFeatureType faceFeatureType);
}
