package com.example.hairbackend.infrastructure.report.repository.Temple;

import com.example.hairbackend.domain.face.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.face.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.face.entity.Enum.FaceTempleType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.report.entity.FaceTempleReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaFaceTempleReportRepository extends JpaRepository<FaceTempleReport, Long> {
    FaceTempleReport findFaceTempleReportByFaceTempleType(FaceTempleType faceTempleType);
}
