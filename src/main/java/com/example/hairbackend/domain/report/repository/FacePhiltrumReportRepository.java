package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FacePhiltrumType;
import com.example.hairbackend.domain.report.entity.FacePhiltrumReport;
import com.example.hairbackend.domain.user.entity.Language;

public interface FacePhiltrumReportRepository {
    FacePhiltrumReport findById(Long facePhiltrumReportId);
    FacePhiltrumReport findByType(FacePhiltrumType facePhiltrumType, Language language);
}
