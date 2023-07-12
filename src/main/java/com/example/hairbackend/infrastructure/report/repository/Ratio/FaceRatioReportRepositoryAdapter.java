package com.example.hairbackend.infrastructure.report.repository.Ratio;

import com.example.hairbackend.domain.face.entity.Enum.FaceRatioType;
import com.example.hairbackend.domain.face.repository.FaceRatioRepository;
import com.example.hairbackend.domain.report.entity.FaceRatioReport;
import com.example.hairbackend.domain.report.repository.FaceRatioReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FaceRatioReportRepositoryAdapter implements FaceRatioReportRepository {

    private final JpaFaceRatioReportRepository jpaFaceRatioReportRepository;

    @Override
    public FaceRatioReport getFaceRatioReportById(Long faceRatioReportId) {
        return jpaFaceRatioReportRepository.findById(faceRatioReportId).get();
    }

    @Override
    public FaceRatioReport getFaceRatioReportByType(FaceRatioType faceRatioType) {
        return jpaFaceRatioReportRepository.findFaceRatioReportByFaceRatioType(faceRatioType);
    }
}
