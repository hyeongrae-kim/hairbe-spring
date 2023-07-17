package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.FaceAnalysisReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaFaceAnalysisReportRepository extends JpaRepository<FaceAnalysisReport, Long> {
    List<FaceAnalysisReport> findByUserId(Long userId);
    List<FaceAnalysisReport> findTop5ByUserIdOrderByCreatedDateDesc(Long userId);
    FaceAnalysisReport findByIdAndUserName(Long faceAnalysisReportId, String username);
}
