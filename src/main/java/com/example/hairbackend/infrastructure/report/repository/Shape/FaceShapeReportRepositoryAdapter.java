package com.example.hairbackend.infrastructure.report.repository.Shape;

import com.example.hairbackend.domain.common.exception.ReportNotFoundException;
import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.report.repository.FaceShapeReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FaceShapeReportRepositoryAdapter implements FaceShapeReportRepository {

    private final JpaFaceShapeReportRepository jpaFaceShapeReportRepository;
    @Override
    public FaceShapeReport findById(Long faceShapeReportId) {
        return jpaFaceShapeReportRepository.findById(faceShapeReportId).orElseThrow(() -> new ReportNotFoundException("얼굴형 보고서를 찾지못했습니다."));
    }

    @Override
    public FaceShapeReport findByType(FaceShapeType faceShapeType, FaceLengthType faceLengthType) {
        return jpaFaceShapeReportRepository.findByFaceShapeTypeAndFaceLengthType(faceShapeType, faceLengthType).orElseThrow(() -> new ReportNotFoundException("얼굴형 보고서를 찾지못했습니다."));
    }
}
