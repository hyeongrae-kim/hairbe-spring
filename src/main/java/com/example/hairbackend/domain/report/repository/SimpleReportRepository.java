package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.face.entity.FaceImage;
import com.example.hairbackend.domain.report.entity.SimpleReport;

import java.util.Optional;

public interface SimpleReportRepository {
    Optional<SimpleReport> findById(Long reportId);
}
