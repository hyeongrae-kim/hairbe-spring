package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceRatioType;
import com.example.hairbackend.domain.report.entity.FaceRatioReport;
import com.example.hairbackend.domain.user.entity.Language;

public interface FaceRatioReportRepository {
    FaceRatioReport findById(Long faceRatioReportId);
    FaceRatioReport findByType(FaceRatioType faceRatioType, Language language);
}
