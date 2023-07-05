package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.common.exception.PartReportNotFoundException;
import com.example.hairbackend.domain.face.entity.FaceRatioType;
import com.example.hairbackend.domain.face.entity.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.report.repository.PartReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PartReportRepositoryAdapter implements PartReportRepository {
    private final JpaPartReportRepository jpaPartReportRepository;

    @Override
    public FaceShapeReport findByFaceRatioTypeAndFaceShapeType(FaceRatioType faceRatioType, FaceShapeType faceShapeType) {
        return jpaPartReportRepository.findByFaceRatioTypeAndFaceShapeType(faceRatioType, faceShapeType).orElseThrow(() -> new PartReportNotFoundException("요약결과보고서를 찾을 수 없습니다."));
    }

    @Override
    public void save(FaceShapeReport faceShapeReport) {
        jpaPartReportRepository.save(faceShapeReport);
    }
}