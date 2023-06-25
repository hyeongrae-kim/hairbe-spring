package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.SimpleReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaSimpleReportRepository extends JpaRepository<SimpleReport, Long> {
}
