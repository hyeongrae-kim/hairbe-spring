package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.face.entity.FaceRatioType;
import com.example.hairbackend.domain.face.entity.FaceShapeType;
import com.example.hairbackend.domain.report.entity.PartReport;

public interface PartReportRepository {
    PartReport findByFaceRatioTypeAndFaceShapeType(FaceRatioType faceRatioType, FaceShapeType faceShapeType);
    void save(PartReport partReport);
}