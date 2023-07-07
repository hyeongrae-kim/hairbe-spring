package com.example.hairbackend.domain.report.service;

import com.example.hairbackend.domain.report.dto.DetailReport;

import java.util.List;

public interface DetailReportService {
    DetailReport create(String username,Long analysisFaceId);
    List<DetailReport> getDetailReportList(String username);
}
