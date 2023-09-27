package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceRatioType;
import com.example.hairbackend.domain.report.entity.FaceRatioReport;

public interface FaceRatioReportRepository {
    FaceRatioReport findById(Long faceRatioReportId);
    FaceRatioReport findByType(FaceRatioType faceRatioType);
}
