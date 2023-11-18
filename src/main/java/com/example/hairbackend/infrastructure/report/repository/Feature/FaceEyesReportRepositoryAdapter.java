package com.example.hairbackend.infrastructure.report.repository.Feature;

import com.example.hairbackend.domain.common.exception.ReportNotFoundException;
import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceEyesSizeType;
import com.example.hairbackend.domain.report.entity.FaceEyesReport;
import com.example.hairbackend.domain.report.repository.FaceEyesReportRepository;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FaceEyesReportRepositoryAdapter implements FaceEyesReportRepository {
    private final JpaFaceEyesReportRepository jpaFaceEyesReportRepository;
    @Override
    public FaceEyesReport findById(Long faceEyesReportId) {
        return jpaFaceEyesReportRepository.findById(faceEyesReportId).orElseThrow(() -> new ReportNotFoundException("눈 보고서를 찾지 못했습니다."));
    }

    @Override
    public FaceEyesReport findByType(FaceEyesSizeType faceEyesSizeType, Language language) {
        return jpaFaceEyesReportRepository.findByFaceEyesSizeTypeAndLanguage(faceEyesSizeType, language).orElseThrow(() -> new ReportNotFoundException("눈 보고서를 찾지 못했습니다."));
    }
}
