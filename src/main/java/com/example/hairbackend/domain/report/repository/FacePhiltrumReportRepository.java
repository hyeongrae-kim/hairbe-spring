package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.face.entity.Enum.FacePhiltrumType;
import com.example.hairbackend.domain.report.entity.FacePhiltrumReport;

public interface FacePhiltrumReportRepository {
    FacePhiltrumReport getFacePhiltrumReportById(Long facePhiltrumReportId);
    FacePhiltrumReport getFacePhiltrumReportByType(FacePhiltrumType facePhiltrumType);
}
