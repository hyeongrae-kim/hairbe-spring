package com.example.hairbackend.infrastructure.report.repository.Temple;

import com.example.hairbackend.domain.face.entity.Enum.FaceTempleType;
import com.example.hairbackend.domain.report.entity.FaceTempleReport;
import com.example.hairbackend.domain.report.repository.FaceTempleReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FaceTempleReportRepositoryAdapter implements FaceTempleReportRepository {
    private final JpaFaceTempleReportRepository jpaFaceTempleReportRepository;
    @Override
    public FaceTempleReport getFaceTempleReportById(Long faceTempleReportId) {
        return jpaFaceTempleReportRepository.findById(faceTempleReportId).get();
    }

    @Override
    public FaceTempleReport getFaceTempleReportByType(FaceTempleType faceTempleType) {
        return jpaFaceTempleReportRepository.findFaceTempleReportByFaceTempleType(faceTempleType);
    }
}
