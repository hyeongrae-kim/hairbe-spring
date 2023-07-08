package com.example.hairbackend.domain.report.service;

import com.example.hairbackend.domain.report.dto.DetailReport;
import com.example.hairbackend.domain.report.entity.UserFaceAnalysisResults;

import java.util.List;

public interface DetailReportService {
    DetailReport create(String username, Long analysisFaceId);
    DetailReport createDetailReport(Long userFaceAnalysisResultsId);
    List<UserFaceAnalysisResults> getAllUserFaceAnalysisResults(String username);
}
