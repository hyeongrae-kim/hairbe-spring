package com.example.hairbackend.infrastructure.report.repository.Ratio;

import com.example.hairbackend.domain.common.exception.ReportNotFoundException;
import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceRatioType;
import com.example.hairbackend.domain.report.entity.FaceRatioReport;
import com.example.hairbackend.domain.report.repository.FaceRatioReportRepository;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FaceRatioReportRepositoryAdapter implements FaceRatioReportRepository {

    private final JpaFaceRatioReportRepository jpaFaceRatioReportRepository;

    @Override
    public FaceRatioReport findById(Long faceRatioReportId) {
        return jpaFaceRatioReportRepository.findById(faceRatioReportId).orElseThrow(() -> new ReportNotFoundException("얼굴 비율 보고서를 찾지 못했습니다."));
    }

    @Override
    public FaceRatioReport findByType(FaceRatioType faceRatioType, Language language) {
        return jpaFaceRatioReportRepository.findByFaceRatioTypeAndLanguage(faceRatioType, language).orElseThrow(() -> new ReportNotFoundException("얼굴 비율 보고서를 찾지 못했습니다."));
    }
}
