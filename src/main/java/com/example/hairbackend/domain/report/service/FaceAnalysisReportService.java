package com.example.hairbackend.domain.report.service;

import com.example.hairbackend.domain.report.entity.FaceAnalysisReport;
import com.example.hairbackend.application.report.dto.FaceAnalysisReportDto;

import java.util.List;

public interface FaceAnalysisReportService {
    FaceAnalysisReportDto create(String username, Long analysisFaceId);
    FaceAnalysisReportDto createFaceAnalysisReportDto(Long userFaceAnalysisResultsId);
    List<FaceAnalysisReport> getLatestFaceAnalysisReport(String username);
}
