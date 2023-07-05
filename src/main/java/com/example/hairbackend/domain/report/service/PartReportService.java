package com.example.hairbackend.domain.report.service;

import com.example.hairbackend.domain.face.entity.FaceRatioType;
import com.example.hairbackend.domain.face.entity.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;

public interface PartReportService {
    FaceShapeReport getPartReport(FaceRatioType faceRatioType, FaceShapeType faceShapeType);
}