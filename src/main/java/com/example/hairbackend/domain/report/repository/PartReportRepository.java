package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.face.entity.FaceRatioType;
import com.example.hairbackend.domain.face.entity.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;

public interface PartReportRepository {
    FaceShapeReport findByFaceRatioTypeAndFaceShapeType(FaceRatioType faceRatioType, FaceShapeType faceShapeType);
    void save(FaceShapeReport faceShapeReport);
}