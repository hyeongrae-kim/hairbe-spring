package com.example.hairbackend.domain.report.service;

import com.example.hairbackend.domain.face.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.face.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;

public interface PartReportService {
    FaceShapeReport getPartReport(FaceLengthType faceLengthType, FaceShapeType faceShapeType);
}