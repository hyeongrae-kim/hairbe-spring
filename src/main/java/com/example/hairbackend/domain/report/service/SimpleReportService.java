package com.example.hairbackend.domain.report.service;

import com.example.hairbackend.domain.report.entity.SimpleReport;

public interface SimpleReportService {
    SimpleReport getSimpleReport(Long reportId);
}