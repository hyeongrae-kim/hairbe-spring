package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.face.entity.Enum.FaceFeatureType;
import com.example.hairbackend.domain.report.entity.FaceFeatureReport;

public interface FaceFeatureReportRepository {
    FaceFeatureReport getFaceFeatureReportById(Long faceFeatureReportId);
    FaceFeatureReport getFaceFeatureReportByType(FaceFeatureType faceFeatureType);
}
