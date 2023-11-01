package com.example.hairbackend.infrastructure.report.repository.Philtrum;

import com.example.hairbackend.domain.common.exception.ReportNotFoundException;
import com.example.hairbackend.domain.analysisFace.entity.Enum.FacePhiltrumType;
import com.example.hairbackend.domain.report.entity.FacePhiltrumReport;
import com.example.hairbackend.domain.report.repository.FacePhiltrumReportRepository;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FacePhiltrumReportRepositoryAdapter implements FacePhiltrumReportRepository {

    private final JpaFacePhiltrumReportRepository jpaFacePhiltrumReportRepository;
    @Override
    public FacePhiltrumReport findById(Long facePhiltrumReportId) {
        return jpaFacePhiltrumReportRepository.findById(facePhiltrumReportId).orElseThrow(() -> new ReportNotFoundException("인중 보고서를 찾지 못하였습니다."));
    }

    @Override
    public FacePhiltrumReport findByType(FacePhiltrumType facePhiltrumType, Language language) {
        return jpaFacePhiltrumReportRepository.findByFacePhiltrumTypeAndLanguage(facePhiltrumType, language).orElseThrow(() -> new ReportNotFoundException("인중 보고서를 찾지 못하였습니다."));
    }
}
