package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.face.entity.Enum.FaceRatioType;
import com.example.hairbackend.domain.report.entity.FaceRatioReport;

public interface FaceRatioReportRepository {
    FaceRatioReport getFaceRatioReportById(Long faceRatioReportId);
    FaceRatioReport getFaceRatioReportByType(FaceRatioType faceRatioType);
}
