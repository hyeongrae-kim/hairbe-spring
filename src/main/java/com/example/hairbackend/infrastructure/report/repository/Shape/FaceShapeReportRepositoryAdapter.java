package com.example.hairbackend.infrastructure.report.repository.Shape;

import com.example.hairbackend.domain.face.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.face.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.report.repository.FaceShapeReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FaceShapeReportRepositoryAdapter implements FaceShapeReportRepository {

    private final JpaFaceShapeReportRepository jpaFaceShapeReportRepository;
    @Override
    public FaceShapeReport getFaceShapeReportById(Long faceShapeReportId) {
        return jpaFaceShapeReportRepository.findById(faceShapeReportId).get();
    }

    @Override
    public FaceShapeReport getFaceShapeReportByType(FaceShapeType faceShapeType, FaceLengthType faceLengthType) {
        return jpaFaceShapeReportRepository.findFaceShapeReportByFaceShapeTypeAndFaceLengthType(faceShapeType, faceLengthType);
    }
}
