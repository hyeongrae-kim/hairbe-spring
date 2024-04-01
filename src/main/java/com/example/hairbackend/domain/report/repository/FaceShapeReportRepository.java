package com.example.hairbackend.domain.report.repository;


import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.user.entity.Language;

public interface FaceShapeReportRepository {
    FaceShapeReport findById(Long faceShapeReportId);
    FaceShapeReport findByType(FaceShapeType faceShapeType, FaceLengthType faceLengthType, Language language);
}
