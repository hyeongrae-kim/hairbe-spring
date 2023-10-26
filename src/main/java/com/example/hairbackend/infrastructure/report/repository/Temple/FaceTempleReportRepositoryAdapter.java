package com.example.hairbackend.infrastructure.report.repository.Temple;

import com.example.hairbackend.domain.common.exception.ReportNotFoundException;
import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceTempleType;
import com.example.hairbackend.domain.report.entity.FaceTempleReport;
import com.example.hairbackend.domain.report.repository.FaceTempleReportRepository;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FaceTempleReportRepositoryAdapter implements FaceTempleReportRepository {
    private final JpaFaceTempleReportRepository jpaFaceTempleReportRepository;
    @Override
    public FaceTempleReport findById(Long faceTempleReportId) {
        return jpaFaceTempleReportRepository.findById(faceTempleReportId).orElseThrow(() -> new ReportNotFoundException("여백 보고서를 찾지 못했습니다."));
    }

    @Override
    public FaceTempleReport findByType(FaceTempleType faceTempleType, Language language) {
        return jpaFaceTempleReportRepository.findByFaceTempleTypeAndLanguage(faceTempleType, language).orElseThrow(() -> new ReportNotFoundException("여백 보고서를 찾지 못했습니다."));
    }
}
