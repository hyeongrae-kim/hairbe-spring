package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.face.entity.Enum.FaceTempleType;
import com.example.hairbackend.domain.report.entity.FaceTempleReport;

public interface FaceTempleReportRepository {
    FaceTempleReport findById(Long faceTempleReportId);
    FaceTempleReport findByType(FaceTempleType faceTempleType);
}
