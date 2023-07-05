package com.example.hairbackend.domain.report.service;

import com.example.hairbackend.domain.face.entity.FaceLengthType;
import com.example.hairbackend.domain.face.entity.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;

public interface PartReportService {
    FaceShapeReport getPartReport(FaceLengthType faceLengthType, FaceShapeType faceShapeType);
}