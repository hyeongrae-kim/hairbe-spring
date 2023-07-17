package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.report.entity.FaceAnalysisReport;

import java.util.List;

public interface FaceAnalysisReportRepository {

    FaceAnalysisReport save(FaceAnalysisReport faceAnalysisReport);
    FaceAnalysisReport findById(Long userFaceAnalysisResultsId);
    List<FaceAnalysisReport> findAllByUserId(Long userId);
    List<FaceAnalysisReport> findByUserIdOrderByCreatedDateDesc(Long userId);
    FaceAnalysisReport findByIdAndUserName(Long faceAnalysisReportId, String username);
}
