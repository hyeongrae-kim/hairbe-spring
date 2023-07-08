package com.example.hairbackend.domain.face.repository;

import com.example.hairbackend.domain.face.entity.FaceRatio;
import com.example.hairbackend.domain.report.entity.FaceRatioReport;

import java.util.Optional;

public interface FaceRatioRepository {
    FaceRatioReport getFaceRatioReport(Long faceRatioReportId);
}
