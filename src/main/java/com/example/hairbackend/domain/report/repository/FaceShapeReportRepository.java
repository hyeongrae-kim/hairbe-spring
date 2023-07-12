package com.example.hairbackend.domain.report.repository;


import com.example.hairbackend.domain.face.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.face.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;

public interface FaceShapeReportRepository {
    FaceShapeReport getFaceShapeReportById(Long faceShapeReportId);
    FaceShapeReport getFaceShapeReportByType(FaceShapeType faceShapeType, FaceLengthType faceLengthType);
}
