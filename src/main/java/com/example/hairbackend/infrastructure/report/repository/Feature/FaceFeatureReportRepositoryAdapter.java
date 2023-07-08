package com.example.hairbackend.infrastructure.report.repository.Feature;

import com.example.hairbackend.domain.face.entity.Enum.FaceFeatureType;
import com.example.hairbackend.domain.report.entity.FaceFeatureReport;
import com.example.hairbackend.domain.report.repository.FaceFeatureReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FaceFeatureReportRepositoryAdapter implements FaceFeatureReportRepository {
    private final JpaFaceFeatureReportRepository jpaFaceFeatureReportRepository;
    @Override
    public FaceFeatureReport getFaceFeatureReportById(Long faceFeatureReportId) {
        return jpaFaceFeatureReportRepository.findById(faceFeatureReportId).get();
    }

    @Override
    public FaceFeatureReport getFaceFeatureReportByType(FaceFeatureType faceFeatureType) {
        return jpaFaceFeatureReportRepository.findFaceFeatureReportByFaceFeatureType(faceFeatureType);
    }
}
