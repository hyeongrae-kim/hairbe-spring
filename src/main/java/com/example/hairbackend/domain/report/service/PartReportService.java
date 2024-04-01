package com.example.hairbackend.domain.report.service;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.user.entity.Language;

public interface PartReportService {
    FaceShapeReport getPartReport(FaceLengthType faceLengthType, FaceShapeType faceShapeType, Language language);
}