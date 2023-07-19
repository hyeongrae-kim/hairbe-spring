package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.common.exception.FileNotFoundException;
import com.example.hairbackend.domain.common.exception.ReportNotFoundException;
import com.example.hairbackend.domain.report.entity.FaceAnalysisReport;
import com.example.hairbackend.domain.report.repository.FaceAnalysisReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class FaceAnalysisReportRepositoryAdapter implements FaceAnalysisReportRepository {

    private final JpaFaceAnalysisReportRepository jpaFaceAnalysisReportRepository;

    @Override
    public FaceAnalysisReport save(FaceAnalysisReport faceAnalysisReport) {
        return jpaFaceAnalysisReportRepository.save(faceAnalysisReport);
    }

    @Override
    public FaceAnalysisReport findById(Long userFaceAnalysisResultsId) {
        return jpaFaceAnalysisReportRepository.findById(userFaceAnalysisResultsId).orElseThrow(() -> new ReportNotFoundException("검사 결과를 찾지 못했습니다."));
    }

    @Override
    public List<FaceAnalysisReport> findAllByUserId(Long userId) {
        return jpaFaceAnalysisReportRepository.findByUserId(userId);
    }

    @Override
    public List<FaceAnalysisReport> findByUserIdOrderByCreatedDateDesc(Long userId) {
        return jpaFaceAnalysisReportRepository.findTop5ByUserIdOrderByCreatedDateDesc(userId);
    }

    @Override
    public FaceAnalysisReport findByIdAndUserName(Long faceAnalysisReportId, String username) {
        return jpaFaceAnalysisReportRepository.findByIdAndUserName(faceAnalysisReportId,username);
    }
}
