package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceEyesSizeType;
import com.example.hairbackend.domain.report.entity.FaceEyesReport;
import com.example.hairbackend.domain.user.entity.Language;

public interface FaceEyesReportRepository {
    FaceEyesReport findById(Long faceFeatureReportId);
    FaceEyesReport findByType(FaceEyesSizeType faceEyesSizeType, Language language);
}
