package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.report.dto.DetailReport;

import java.util.List;

public interface DetailReportRepository {
    DetailReport save(DetailReport detailReport);
    List<DetailReport> findByUserName(String username);
}
